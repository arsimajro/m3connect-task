package com.m3connect.fullstack_task.feature_locales;

import com.m3connect.fullstack_task.events.BeforeDeleteFeatures;
import com.m3connect.fullstack_task.features.Features;
import com.m3connect.fullstack_task.features.FeaturesRepository;
import com.m3connect.fullstack_task.util.NotFoundException;
import com.m3connect.fullstack_task.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class FeatureLocalesService {

    private final FeatureLocalesRepository featureLocalesRepository;
    private final FeaturesRepository featuresRepository;

    public FeatureLocalesService(final FeatureLocalesRepository featureLocalesRepository,
            final FeaturesRepository featuresRepository) {
        this.featureLocalesRepository = featureLocalesRepository;
        this.featuresRepository = featuresRepository;
    }

    public List<FeatureLocalesDTO> findAll() {
        final List<FeatureLocales> featureLocaleses = featureLocalesRepository.findAll(Sort.by("id"));
        return featureLocaleses.stream()
                .map(featureLocales -> mapToDTO(featureLocales, new FeatureLocalesDTO()))
                .toList();
    }

    public FeatureLocalesDTO get(final Long id) {
        return featureLocalesRepository.findById(id)
                .map(featureLocales -> mapToDTO(featureLocales, new FeatureLocalesDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final FeatureLocalesDTO featureLocalesDTO) {
        final FeatureLocales featureLocales = new FeatureLocales();
        mapToEntity(featureLocalesDTO, featureLocales);
        return featureLocalesRepository.save(featureLocales).getId();
    }

    public void update(final Long id, final FeatureLocalesDTO featureLocalesDTO) {
        final FeatureLocales featureLocales = featureLocalesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(featureLocalesDTO, featureLocales);
        featureLocalesRepository.save(featureLocales);
    }

    public void delete(final Long id) {
        final FeatureLocales featureLocales = featureLocalesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        featureLocalesRepository.delete(featureLocales);
    }

    private FeatureLocalesDTO mapToDTO(final FeatureLocales featureLocales,
            final FeatureLocalesDTO featureLocalesDTO) {
        featureLocalesDTO.setId(featureLocales.getId());
        featureLocalesDTO.setLocale(featureLocales.getLocale());
        featureLocalesDTO.setLabel(featureLocales.getLabel());
        featureLocalesDTO.setFeatures(featureLocales.getFeatures() == null ? null : featureLocales.getFeatures().getId());
        return featureLocalesDTO;
    }

    private FeatureLocales mapToEntity(final FeatureLocalesDTO featureLocalesDTO,
            final FeatureLocales featureLocales) {
        featureLocales.setLocale(featureLocalesDTO.getLocale());
        featureLocales.setLabel(featureLocalesDTO.getLabel());
        final Features features = featureLocalesDTO.getFeatures() == null ? null : featuresRepository.findById(featureLocalesDTO.getFeatures())
                .orElseThrow(() -> new NotFoundException("features not found"));
        featureLocales.setFeatures(features);
        return featureLocales;
    }

    @EventListener(BeforeDeleteFeatures.class)
    public void on(final BeforeDeleteFeatures event) {
        final ReferencedException referencedException = new ReferencedException();
        final FeatureLocales featuresFeatureLocales = featureLocalesRepository.findFirstByFeaturesId(event.getId());
        if (featuresFeatureLocales != null) {
            referencedException.setKey("features.featureLocales.features.referenced");
            referencedException.addParam(featuresFeatureLocales.getId());
            throw referencedException;
        }
    }

}
