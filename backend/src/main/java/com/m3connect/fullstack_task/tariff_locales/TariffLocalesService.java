package com.m3connect.fullstack_task.tariff_locales;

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
public class TariffLocalesService {

    private final TariffLocalesRepository tariffLocalesRepository;
    private final TariffsRepository tariffsRepository;

    public TariffLocalesService(final TariffLocalesRepository tariffLocalesRepository,
            final TariffsRepository tariffsRepository) {
        this.tariffLocalesRepository = tariffLocalesRepository;
        this.tariffsRepository = tariffsRepository;
    }

    public List<TariffLocalesDTO> findAll() {
        final List<TariffLocales> tariffLocaleses = tariffLocalesRepository.findAll(Sort.by("id"));
        return tariffLocaleses.stream()
                .map(tariffLocales -> mapToDTO(tariffLocales, new TariffLocalesDTO()))
                .toList();
    }

    public TariffLocalesDTO get(final Long id) {
        return tariffLocalesRepository.findById(id)
                .map(tariffLocales -> mapToDTO(tariffLocales, new TariffLocalesDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final TariffLocalesDTO tariffLocalesDTO) {
        final TariffLocales tariffLocales = new TariffLocales();
        mapToEntity(tariffLocalesDTO, tariffLocales);
        return tariffLocalesRepository.save(tariffLocales).getId();
    }

    public void update(final Long id, final TariffLocalesDTO tariffLocalesDTO) {
        final TariffLocales tariffLocales = tariffLocalesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(tariffLocalesDTO, tariffLocales);
        tariffLocalesRepository.save(tariffLocales);
    }

    public void delete(final Long id) {
        final TariffLocales tariffLocales = tariffLocalesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        tariffLocalesRepository.delete(tariffLocales);
    }

    private TariffLocalesDTO mapToDTO(final TariffLocales tariffLocales,
            final TariffLocalesDTO tariffLocalesDTO) {
        tariffLocalesDTO.setId(tariffLocales.getId());
        tariffLocalesDTO.setLocale(tariffLocales.getLocale());
        tariffLocalesDTO.setName(tariffLocales.getName());
        tariffLocalesDTO.setShortDesc(tariffLocales.getShortDesc());
        tariffLocalesDTO.setLongDesc(tariffLocales.getLongDesc());
        tariffLocalesDTO.setTariffs(tariffLocales.getTariffs() == null ? null : tariffLocales.getTariffs().getId());
        return tariffLocalesDTO;
    }

    private TariffLocales mapToEntity(final TariffLocalesDTO tariffLocalesDTO,
            final TariffLocales tariffLocales) {
        tariffLocales.setLocale(tariffLocalesDTO.getLocale());
        tariffLocales.setName(tariffLocalesDTO.getName());
        tariffLocales.setShortDesc(tariffLocalesDTO.getShortDesc());
        tariffLocales.setLongDesc(tariffLocalesDTO.getLongDesc());
        final Tariffs tariffs = tariffLocalesDTO.getTariffs() == null ? null : tariffsRepository.findById(tariffLocalesDTO.getTariffs())
                .orElseThrow(() -> new NotFoundException("tariffs not found"));
        tariffLocales.setTariffs(tariffs);
        return tariffLocales;
    }

    @EventListener(BeforeDeleteTariffs.class)
    public void on(final BeforeDeleteTariffs event) {
        final ReferencedException referencedException = new ReferencedException();
        final TariffLocales tariffsTariffLocales = tariffLocalesRepository.findFirstByTariffsId(event.getId());
        if (tariffsTariffLocales != null) {
            referencedException.setKey("tariffs.tariffLocales.tariffs.referenced");
            referencedException.addParam(tariffsTariffLocales.getId());
            throw referencedException;
        }
    }

}
