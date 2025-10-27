package com.m3connect.fullstack_task.tariff_feature_values;

import com.m3connect.fullstack_task.features.Features;
import com.m3connect.fullstack_task.tariffs.Tariffs;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;


@Entity
@Table(name = "TariffFeatureValueses")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class TariffFeatureValues {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Double valueNumber;

    @Column
    private String valueText;

    @Column(columnDefinition = "tinyint", length = 1)
    private Boolean isUnlimited;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tariffs_id")
    private Tariffs tariffs;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "features_id")
    private Features features;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

}
