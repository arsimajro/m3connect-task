package com.m3connect.fullstack_task.feature_locales;

import org.springframework.data.jpa.repository.JpaRepository;


public interface FeatureLocalesRepository extends JpaRepository<FeatureLocales, Long> {

    FeatureLocales findFirstByFeaturesId(Long id);

}
