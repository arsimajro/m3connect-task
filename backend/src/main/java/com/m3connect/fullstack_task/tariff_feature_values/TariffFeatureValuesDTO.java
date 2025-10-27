package com.m3connect.fullstack_task.tariff_feature_values;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TariffFeatureValuesDTO {

    private Long id;

    private Double valueNumber;

    @Size(max = 255)
    private String valueText;

    @JsonProperty("isUnlimited")
    private Boolean isUnlimited;

    private Long tariffs;

    private Long features;

}
