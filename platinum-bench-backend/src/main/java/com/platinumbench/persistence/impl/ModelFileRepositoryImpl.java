package com.platinumbench.persistence.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.platinumbench.domain.ModelFile;
import com.platinumbench.persistence.ModelFileJpaRepository;
import com.platinumbench.persistence.ModelFileRepository;
import com.platinumbench.persistence.entity.ModelFileEntity;

@Repository
public class ModelFileRepositoryImpl implements ModelFileRepository{
    private final ModelFileJpaRepository jpa;

    public ModelFileRepositoryImpl(ModelFileJpaRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public List<ModelFile> getAll(){
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<ModelFile> getById(Long id){
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<ModelFile> getBySha256(String sha256){
        return jpa.findBySha256(sha256).map(this::toDomain);
    }

    @Override
    public ModelFile create(ModelFile modelFile){
        ModelFileEntity saved = jpa.save(toEntity(modelFile));
        return toDomain(saved);
    }

    @Override
    public ModelFile update(ModelFile modelFile){
        ModelFileEntity updated = jpa.save(toEntity(modelFile));
        return toDomain(updated);
    }

    @Override
    public void delete(Long id){
        jpa.deleteById(id);
    }

    private ModelFile toDomain(ModelFileEntity entity){
        return new ModelFile(
            entity.getId(),
            entity.getModelId(),
            entity.getQuant(),
            entity.getSizeBytes(),
            entity.getSha256()
        );
    }

    private ModelFileEntity toEntity(ModelFile modelFile){
        ModelFileEntity entity = new ModelFileEntity();
        entity.setId(modelFile.getId());
        entity.setModelId(modelFile.getModelId());
        entity.setQuant(modelFile.getQuant());
        entity.setSizeBytes(modelFile.getSizeBytes());
        entity.setSha256(modelFile.getSha256());

        return entity;
    }
}
