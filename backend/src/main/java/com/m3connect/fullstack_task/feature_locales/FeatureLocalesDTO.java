package com.m3connect.fullstack_task.feature_locales;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class FeatureLocalesDTO {

    private Long id;

    @Size(max = 255)
    private String locale;

    @Size(max = 255)
    private String label;

    private Long features;

}
