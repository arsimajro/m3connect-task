package com.m3connect.fullstack_task.tariffs;

import com.m3connect.fullstack_task.events.BeforeDeleteTariffs;
import com.m3connect.fullstack_task.util.NotFoundException;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class TariffsService {

    private final TariffsRepository tariffsRepository;
    private final ApplicationEventPublisher publisher;

    public TariffsService(final TariffsRepository tariffsRepository,
            final ApplicationEventPublisher publisher) {
        this.tariffsRepository = tariffsRepository;
        this.publisher = publisher;
    }

    public List<TariffsDTO> findAll() {
        final List<Tariffs> tariffses = tariffsRepository.findAll(Sort.by("id"));
        return tariffses.stream()
                .map(tariffs -> mapToDTO(tariffs, new TariffsDTO()))
                .toList();
    }

    public TariffsDTO get(final Long id) {
        return tariffsRepository.findById(id)
                .map(tariffs -> mapToDTO(tariffs, new TariffsDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final TariffsDTO tariffsDTO) {
        final Tariffs tariffs = new Tariffs();
        mapToEntity(tariffsDTO, tariffs);
        return tariffsRepository.save(tariffs).getId();
    }

    public void update(final Long id, final TariffsDTO tariffsDTO) {
        final Tariffs tariffs = tariffsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(tariffsDTO, tariffs);
        tariffsRepository.save(tariffs);
    }

    public void delete(final Long id) {
        final Tariffs tariffs = tariffsRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteTariffs(id));
        tariffsRepository.delete(tariffs);
    }

    private TariffsDTO mapToDTO(final Tariffs tariffs, final TariffsDTO tariffsDTO) {
        tariffsDTO.setId(tariffs.getId());
        tariffsDTO.setName(tariffs.getName());
        tariffsDTO.setDurationQuantity(tariffs.getDurationQuantity());
        tariffsDTO.setDurationUnit(tariffs.getDurationUnit());
        tariffsDTO.setPrice(tariffs.getPrice());
        tariffsDTO.setPriceCurrency(tariffs.getPriceCurrency());
        return tariffsDTO;
    }

    private Tariffs mapToEntity(final TariffsDTO tariffsDTO, final Tariffs tariffs) {
        tariffs.setName(tariffsDTO.getName());
        tariffs.setDurationQuantity(tariffsDTO.getDurationQuantity());
        tariffs.setDurationUnit(tariffsDTO.getDurationUnit());
        tariffs.setPrice(tariffsDTO.getPrice());
        tariffs.setPriceCurrency(tariffsDTO.getPriceCurrency());
        return tariffs;
    }

}
