package com.m3connect.fullstack_task.features;

import com.m3connect.fullstack_task.feature_locales.FeatureLocales;
import com.m3connect.fullstack_task.tariff_feature_values.TariffFeatureValues;
import com.m3connect.fullstack_task.tariffs.Tariffs;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "Featureses")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Features {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100, name = "\"key\"")
    private String key;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DataType dataType;

    @Column(nullable = false)
    private String value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tariff_id")
    private Tariffs tariff;

    @OneToMany(mappedBy = "features")
    private Set<TariffFeatureValues> tariffFeatureValues = new HashSet<>();

    @OneToMany(mappedBy = "features")
    private Set<FeatureLocales> featureLocales = new HashSet<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

}
