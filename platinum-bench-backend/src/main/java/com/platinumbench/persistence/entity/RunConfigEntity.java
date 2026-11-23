package com.platinumbench.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "run_config")
@Entity 
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 

public class RunConfigEntity{
    @Id 
    @Column(name = "config_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "n_gpu_layers")
    private int ngpuLayers;

    @Column(name = "ctx_size")
    private int ctxSize;

    @Column(name = "batch_size")
    private int batchSize;

    @Column(name = "flash_attn")
    private boolean flashAttn;

    @Column 
    private int threads;
}
