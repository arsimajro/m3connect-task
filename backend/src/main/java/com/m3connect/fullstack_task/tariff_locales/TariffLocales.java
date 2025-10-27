package com.m3connect.fullstack_task.tariff_locales;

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
@Table(name = "TariffLocaleses")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class TariffLocales {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String locale;

    @Column
    private String name;

    @Column
    private String shortDesc;

    @Column(columnDefinition = "longtext")
    private String longDesc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tariffs_id")
    private Tariffs tariffs;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

}
