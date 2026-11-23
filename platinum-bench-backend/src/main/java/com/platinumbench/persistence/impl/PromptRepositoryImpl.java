package com.platinumbench.persistence.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.platinumbench.domain.Prompt;
import com.platinumbench.persistence.PromptJpaRepository;
import com.platinumbench.persistence.PromptRepository;
import com.platinumbench.persistence.entity.PromptEntity;

@Repository
public class PromptRepositoryImpl implements PromptRepository{
    private final PromptJpaRepository jpa;

    public PromptRepositoryImpl(PromptJpaRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public List<Prompt> getAll(){
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Prompt> getById(Long id){
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Prompt create(Prompt prompt){
        PromptEntity saved = jpa.save(toEntity(prompt));
        return toDomain(saved);
    }

    @Override
    public Prompt update(Prompt prompt){
        PromptEntity updated = jpa.save(toEntity(prompt));
        return toDomain(updated);
    }

    @Override
    public void delete(Long id){
        jpa.deleteById(id);
    }

    private Prompt toDomain(PromptEntity entity){
        return new Prompt(
            entity.getId(),
            entity.getPromptText(),
            entity.getExpectedAnswer()
        );
    }

    private PromptEntity toEntity(Prompt prompt){
        PromptEntity entity = new PromptEntity();
        entity.setId(prompt.getId());
        entity.setPromptText(prompt.getPromptText());
        entity.setExpectedAnswer(prompt.getExpectedAnswer());

        return entity;
    }
}
