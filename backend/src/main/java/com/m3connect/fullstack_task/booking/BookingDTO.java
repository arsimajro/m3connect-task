package com.m3connect.fullstack_task.booking;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BookingDTO {

    private Long id;

    @NotNull
    private LocalDateTime bookedUntil;

    @NotNull
    @BookingTariffUnique
    private Long tariff;

}
