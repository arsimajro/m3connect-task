package com.m3connect.fullstack_task.tariff_feature_values;

import org.springframework.data.jpa.repository.JpaRepository;


public interface TariffFeatureValuesRepository extends JpaRepository<TariffFeatureValues, Long> {

    TariffFeatureValues findFirstByTariffsId(Long id);

    TariffFeatureValues findFirstByFeaturesId(Long id);

}
