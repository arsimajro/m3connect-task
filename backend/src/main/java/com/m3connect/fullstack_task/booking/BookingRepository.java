package com.m3connect.fullstack_task.booking;

import org.springframework.data.jpa.repository.JpaRepository;


public interface BookingRepository extends JpaRepository<Booking, Long> {

    Booking findFirstByTariffId(Long id);

    boolean existsByTariffId(Long id);

}
