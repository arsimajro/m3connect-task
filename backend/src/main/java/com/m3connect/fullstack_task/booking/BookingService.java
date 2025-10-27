package com.m3connect.fullstack_task.booking;

import com.m3connect.fullstack_task.events.BeforeDeleteTariffs;
import com.m3connect.fullstack_task.tariffs.Tariffs;
import com.m3connect.fullstack_task.tariffs.TariffsRepository;
import com.m3connect.fullstack_task.util.NotFoundException;
import com.m3connect.fullstack_task.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TariffsRepository tariffsRepository;

    public BookingService(final BookingRepository bookingRepository,
            final TariffsRepository tariffsRepository) {
        this.bookingRepository = bookingRepository;
        this.tariffsRepository = tariffsRepository;
    }

    public List<BookingDTO> findAll() {
        final List<Booking> bookings = bookingRepository.findAll(Sort.by("id"));
        return bookings.stream()
                .map(booking -> mapToDTO(booking, new BookingDTO()))
                .toList();
    }

    public BookingDTO get(final Long id) {
        return bookingRepository.findById(id)
                .map(booking -> mapToDTO(booking, new BookingDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final BookingDTO bookingDTO) {
        final Booking booking = new Booking();
        mapToEntity(bookingDTO, booking);
        return bookingRepository.save(booking).getId();
    }

    public void update(final Long id, final BookingDTO bookingDTO) {
        final Booking booking = bookingRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(bookingDTO, booking);
        bookingRepository.save(booking);
    }

    public void delete(final Long id) {
        final Booking booking = bookingRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        bookingRepository.delete(booking);
    }

    private BookingDTO mapToDTO(final Booking booking, final BookingDTO bookingDTO) {
        bookingDTO.setId(booking.getId());
        bookingDTO.setBookedUntil(booking.getBookedUntil());
        bookingDTO.setTariff(booking.getTariff() == null ? null : booking.getTariff().getId());
        return bookingDTO;
    }

    private Booking mapToEntity(final BookingDTO bookingDTO, final Booking booking) {
        booking.setBookedUntil(bookingDTO.getBookedUntil());
        final Tariffs tariff = bookingDTO.getTariff() == null ? null : tariffsRepository.findById(bookingDTO.getTariff())
                .orElseThrow(() -> new NotFoundException("tariff not found"));
        booking.setTariff(tariff);
        return booking;
    }

    public boolean tariffExists(final Long id) {
        return bookingRepository.existsByTariffId(id);
    }

    @EventListener(BeforeDeleteTariffs.class)
    public void on(final BeforeDeleteTariffs event) {
        final ReferencedException referencedException = new ReferencedException();
        final Booking tariffBooking = bookingRepository.findFirstByTariffId(event.getId());
        if (tariffBooking != null) {
            referencedException.setKey("tariffs.booking.tariff.referenced");
            referencedException.addParam(tariffBooking.getId());
            throw referencedException;
        }
    }

}
