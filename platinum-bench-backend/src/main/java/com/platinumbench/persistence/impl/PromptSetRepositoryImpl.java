package com.platinumbench.persistence.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.platinumbench.domain.PromptSet;
import com.platinumbench.persistence.PromptSetJpaRepository;
import com.platinumbench.persistence.PromptSetRepository;
import com.platinumbench.persistence.entity.PromptSetEntity;

@Repository
public class PromptSetRepositoryImpl implements PromptSetRepository{
    private final PromptSetJpaRepository jpa;

    public PromptSetRepositoryImpl(PromptSetJpaRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public List<PromptSet> getAll(){
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<PromptSet> getById(Long id){
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<PromptSet> getByName(String name){
        return jpa.findByName(name).map(this::toDomain);
    }

    @Override
    public PromptSet create(PromptSet promptSet){
        PromptSetEntity saved = jpa.save(toEntity(promptSet));
        return toDomain(saved);
    }

    @Override
    public PromptSet update(PromptSet promptSet){
        PromptSetEntity updated = jpa.save(toEntity(promptSet));
        return toDomain(updated);
    }

    @Override
    public void delete(Long id){
        jpa.deleteById(id);
    }

    private PromptSet toDomain(PromptSetEntity entity){
        return new PromptSet(
            entity.getId(),
            entity.getName(),
            entity.getDescription()
        );
    }

    private PromptSetEntity toEntity(PromptSet promptSet){
        PromptSetEntity entity = new PromptSetEntity();
        entity.setId(promptSet.getId());
        entity.setName(promptSet.getName());
        entity.setDescription(promptSet.getDescription());

        return entity;
    }
}
