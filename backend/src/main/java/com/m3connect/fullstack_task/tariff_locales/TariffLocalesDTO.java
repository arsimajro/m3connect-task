package com.m3connect.fullstack_task.tariff_locales;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TariffLocalesDTO {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String locale;

    @Size(max = 255)
    private String name;

    @Size(max = 255)
    private String shortDesc;

    private String longDesc;

    private Long tariffs;

}
