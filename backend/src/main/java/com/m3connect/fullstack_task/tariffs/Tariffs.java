package com.m3connect.fullstack_task.tariffs;

import com.m3connect.fullstack_task.booking.Booking;
import com.m3connect.fullstack_task.features.Features;
import com.m3connect.fullstack_task.tariff_feature_values.TariffFeatureValues;
import com.m3connect.fullstack_task.tariff_locales.TariffLocales;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;


@Entity
@Table(name = "Tariffses")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Tariffs {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer durationQuantity;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DurationUnit durationUnit;

    @Column
    private Double price;

    @Column
    @Enumerated(EnumType.STRING)
    private Currency priceCurrency;

    @OneToMany(mappedBy = "tariff")
    private Set<Features> features = new HashSet<>();

    @OneToOne(mappedBy = "tariff", fetch = FetchType.LAZY)
    private Booking booking;

    @OneToMany(mappedBy = "tariffs")
    private Set<TariffFeatureValues> tariffFeatureValues = new HashSet<>();

    @OneToMany(mappedBy = "tariffs")
    private Set<TariffLocales> tariffLocales = new HashSet<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

}
