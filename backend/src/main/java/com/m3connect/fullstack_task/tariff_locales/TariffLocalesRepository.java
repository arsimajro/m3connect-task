package com.m3connect.fullstack_task.tariff_locales;

import org.springframework.data.jpa.repository.JpaRepository;


public interface TariffLocalesRepository extends JpaRepository<TariffLocales, Long> {

    TariffLocales findFirstByTariffsId(Long id);

}
