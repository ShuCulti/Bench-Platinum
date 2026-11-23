package com.platinumbench.persistence.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.platinumbench.domain.RunConfig;
import com.platinumbench.persistence.RunConfigJpaRepository;
import com.platinumbench.persistence.RunConfigRepository;
import com.platinumbench.persistence.entity.RunConfigEntity;

@Repository
public class RunConfigRepositoryImpl implements RunConfigRepository{
    private final RunConfigJpaRepository jpa;

    public RunConfigRepositoryImpl(RunConfigJpaRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public List<RunConfig> getAll(){
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<RunConfig> getById(Long id){
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public RunConfig create(RunConfig runConfig){
        RunConfigEntity saved = jpa.save(toEntity(runConfig));
        return toDomain(saved);
    }

    @Override
    public RunConfig update(RunConfig runConfig){
        RunConfigEntity updated = jpa.save(toEntity(runConfig));
        return toDomain(updated);
    }

    @Override
    public void delete(Long id){
        jpa.deleteById(id);
    }

    private RunConfig toDomain(RunConfigEntity entity){
        return new RunConfig(
            entity.getId(),
            entity.getNgpuLayers(),
            entity.getCtxSize(),
            entity.getBatchSize(),
            entity.isFlashAttn(),
            entity.getThreads()
        );
    }

    private RunConfigEntity toEntity(RunConfig runConfig){
        RunConfigEntity entity = new RunConfigEntity();
        entity.setId(runConfig.getId());
        entity.setNgpuLayers(runConfig.getNgpuLayers());
        entity.setCtxSize(runConfig.getCtxSize());
        entity.setBatchSize(runConfig.getBatchSize());
        entity.setFlashAttn(runConfig.isFlashAttn());
        entity.setThreads(runConfig.getThreads());

        return entity;
    }
}
