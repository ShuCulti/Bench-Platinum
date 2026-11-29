package com.platinumbench.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "telemetry_sample")
@Entity 

public class TelemetrySampleEntity {
    @Id 
    @Column 
    private Long runId;

    @Column
    private LocalDateTime sampledAt;

    @Column
    private int gpuUtilPct;

    @Column
    private int vramUsedMb;

    @Column
    private BigDecimal powerW;

    @Column 
    private BigDecimal tempC;

}
