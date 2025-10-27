package com.m3connect.fullstack_task.tariffs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TariffsDTO {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String name;

    @NotNull
    private Integer durationQuantity;

    @NotNull
    private DurationUnit durationUnit;

    private Double price;

    private Currency priceCurrency;

}
