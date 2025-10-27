package com.m3connect.fullstack_task.features;

import org.springframework.data.jpa.repository.JpaRepository;


public interface FeaturesRepository extends JpaRepository<Features, Long> {

    Features findFirstByTariffId(Long id);

    boolean existsByKeyIgnoreCase(String key);

}
