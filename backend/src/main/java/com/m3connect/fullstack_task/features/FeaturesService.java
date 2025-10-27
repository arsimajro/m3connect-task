package com.m3connect.fullstack_task.features;

import com.m3connect.fullstack_task.events.BeforeDeleteFeatures;
import com.m3connect.fullstack_task.events.BeforeDeleteTariffs;
import com.m3connect.fullstack_task.tariffs.Tariffs;
import com.m3connect.fullstack_task.tariffs.TariffsRepository;
import com.m3connect.fullstack_task.util.NotFoundException;
import com.m3connect.fullstack_task.util.ReferencedException;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class FeaturesService {

    private final FeaturesRepository featuresRepository;
    private final TariffsRepository tariffsRepository;
    private final ApplicationEventPublisher publisher;

    public FeaturesService(final FeaturesRepository featuresRepository,
            final TariffsRepository tariffsRepository, final ApplicationEventPublisher publisher) {
        this.featuresRepository = featuresRepository;
        this.tariffsRepository = tariffsRepository;
        this.publisher = publisher;
    }

    public List<FeaturesDTO> findAll() {
        final List<Features> featureses = featuresRepository.findAll(Sort.by("id"));
        return featureses.stream()
                .map(features -> mapToDTO(features, new FeaturesDTO()))
                .toList();
    }

    public FeaturesDTO get(final Long id) {
        return featuresRepository.findById(id)
                .map(features -> mapToDTO(features, new FeaturesDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final FeaturesDTO featuresDTO) {
        final Features features = new Features();
        mapToEntity(featuresDTO, features);
        return featuresRepository.save(features).getId();
    }

    public void update(final Long id, final FeaturesDTO featuresDTO) {
        final Features features = featuresRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(featuresDTO, features);
        featuresRepository.save(features);
    }

    public void delete(final Long id) {
        final Features features = featuresRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteFeatures(id));
        featuresRepository.delete(features);
    }

    private FeaturesDTO mapToDTO(final Features features, final FeaturesDTO featuresDTO) {
        featuresDTO.setId(features.getId());
        featuresDTO.setKey(features.getKey());
        featuresDTO.setDataType(features.getDataType());
        featuresDTO.setValue(features.getValue());
        featuresDTO.setTariff(features.getTariff() == null ? null : features.getTariff().getId());
        return featuresDTO;
    }

    private Features mapToEntity(final FeaturesDTO featuresDTO, final Features features) {
        features.setKey(featuresDTO.getKey());
        features.setDataType(featuresDTO.getDataType());
        features.setValue(featuresDTO.getValue());
        final Tariffs tariff = featuresDTO.getTariff() == null ? null : tariffsRepository.findById(featuresDTO.getTariff())
                .orElseThrow(() -> new NotFoundException("tariff not found"));
        features.setTariff(tariff);
        return features;
    }

    public boolean keyExists(final String key) {
        return featuresRepository.existsByKeyIgnoreCase(key);
    }

    @EventListener(BeforeDeleteTariffs.class)
    public void on(final BeforeDeleteTariffs event) {
        final ReferencedException referencedException = new ReferencedException();
        final Features tariffFeatures = featuresRepository.findFirstByTariffId(event.getId());
        if (tariffFeatures != null) {
            referencedException.setKey("tariffs.features.tariff.referenced");
            referencedException.addParam(tariffFeatures.getId());
            throw referencedException;
        }
    }

}
