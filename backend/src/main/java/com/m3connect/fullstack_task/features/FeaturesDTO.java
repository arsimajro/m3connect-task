package com.m3connect.fullstack_task.features;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class FeaturesDTO {

    private Long id;

    @NotNull
    @Size(max = 100)
    @FeaturesKeyUnique
    private String key;

    @NotNull
    private DataType dataType;

    @NotNull
    @Size(max = 255)
    private String value;

    private Long tariff;

}
