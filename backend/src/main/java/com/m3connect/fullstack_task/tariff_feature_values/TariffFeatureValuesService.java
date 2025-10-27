package com.m3connect.fullstack_task.tariff_feature_values;

import com.m3connect.fullstack_task.events.BeforeDeleteFeatures;
import com.m3connect.fullstack_task.events.BeforeDeleteTariffs;
import com.m3connect.fullstack_task.features.Features;
import com.m3connect.fullstack_task.features.FeaturesRepository;
import com.m3connect.fullstack_task.tariffs.Tariffs;
import com.m3connect.fullstack_task.tariffs.TariffsRepository;
import com.m3connect.fullstack_task.util.NotFoundException;
import com.m3connect.fullstack_task.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class TariffFeatureValuesService {

    private final TariffFeatureValuesRepository tariffFeatureValuesRepository;
    private final TariffsRepository tariffsRepository;
    private final FeaturesRepository featuresRepository;

    public TariffFeatureValuesService(
            final TariffFeatureValuesRepository tariffFeatureValuesRepository,
            final TariffsRepository tariffsRepository,
            final FeaturesRepository featuresRepository) {
        this.tariffFeatureValuesRepository = tariffFeatureValuesRepository;
        this.tariffsRepository = tariffsRepository;
        this.featuresRepository = featuresRepository;
    }

    public List<TariffFeatureValuesDTO> findAll() {
        final List<TariffFeatureValues> tariffFeatureValueses = tariffFeatureValuesRepository.findAll(Sort.by("id"));
        return tariffFeatureValueses.stream()
                .map(tariffFeatureValues -> mapToDTO(tariffFeatureValues, new TariffFeatureValuesDTO()))
                .toList();
    }

    public TariffFeatureValuesDTO get(final Long id) {
        return tariffFeatureValuesRepository.findById(id)
                .map(tariffFeatureValues -> mapToDTO(tariffFeatureValues, new TariffFeatureValuesDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final TariffFeatureValuesDTO tariffFeatureValuesDTO) {
        final TariffFeatureValues tariffFeatureValues = new TariffFeatureValues();
        mapToEntity(tariffFeatureValuesDTO, tariffFeatureValues);
        return tariffFeatureValuesRepository.save(tariffFeatureValues).getId();
    }

    public void update(final Long id, final TariffFeatureValuesDTO tariffFeatureValuesDTO) {
        final TariffFeatureValues tariffFeatureValues = tariffFeatureValuesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(tariffFeatureValuesDTO, tariffFeatureValues);
        tariffFeatureValuesRepository.save(tariffFeatureValues);
    }

    public void delete(final Long id) {
        final TariffFeatureValues tariffFeatureValues = tariffFeatureValuesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        tariffFeatureValuesRepository.delete(tariffFeatureValues);
    }

    private TariffFeatureValuesDTO mapToDTO(final TariffFeatureValues tariffFeatureValues,
            final TariffFeatureValuesDTO tariffFeatureValuesDTO) {
        tariffFeatureValuesDTO.setId(tariffFeatureValues.getId());
        tariffFeatureValuesDTO.setValueNumber(tariffFeatureValues.getValueNumber());
        tariffFeatureValuesDTO.setValueText(tariffFeatureValues.getValueText());
        tariffFeatureValuesDTO.setIsUnlimited(tariffFeatureValues.getIsUnlimited());
        tariffFeatureValuesDTO.setTariffs(tariffFeatureValues.getTariffs() == null ? null : tariffFeatureValues.getTariffs().getId());
        tariffFeatureValuesDTO.setFeatures(tariffFeatureValues.getFeatures() == null ? null : tariffFeatureValues.getFeatures().getId());
        return tariffFeatureValuesDTO;
    }

    private TariffFeatureValues mapToEntity(final TariffFeatureValuesDTO tariffFeatureValuesDTO,
            final TariffFeatureValues tariffFeatureValues) {
        tariffFeatureValues.setValueNumber(tariffFeatureValuesDTO.getValueNumber());
        tariffFeatureValues.setValueText(tariffFeatureValuesDTO.getValueText());
        tariffFeatureValues.setIsUnlimited(tariffFeatureValuesDTO.getIsUnlimited());
        final Tariffs tariffs = tariffFeatureValuesDTO.getTariffs() == null ? null : tariffsRepository.findById(tariffFeatureValuesDTO.getTariffs())
                .orElseThrow(() -> new NotFoundException("tariffs not found"));
        tariffFeatureValues.setTariffs(tariffs);
        final Features features = tariffFeatureValuesDTO.getFeatures() == null ? null : featuresRepository.findById(tariffFeatureValuesDTO.getFeatures())
                .orElseThrow(() -> new NotFoundException("features not found"));
        tariffFeatureValues.setFeatures(features);
        return tariffFeatureValues;
    }

    @EventListener(BeforeDeleteTariffs.class)
    public void on(final BeforeDeleteTariffs event) {
        final ReferencedException referencedException = new ReferencedException();
        final TariffFeatureValues tariffsTariffFeatureValues = tariffFeatureValuesRepository.findFirstByTariffsId(event.getId());
        if (tariffsTariffFeatureValues != null) {
            referencedException.setKey("tariffs.tariffFeatureValues.tariffs.referenced");
            referencedException.addParam(tariffsTariffFeatureValues.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteFeatures.class)
    public void on(final BeforeDeleteFeatures event) {
        final ReferencedException referencedException = new ReferencedException();
        final TariffFeatureValues featuresTariffFeatureValues = tariffFeatureValuesRepository.findFirstByFeaturesId(event.getId());
        if (featuresTariffFeatureValues != null) {
            referencedException.setKey("features.tariffFeatureValues.features.referenced");
            referencedException.addParam(featuresTariffFeatureValues.getId());
            throw referencedException;
        }
    }

}
