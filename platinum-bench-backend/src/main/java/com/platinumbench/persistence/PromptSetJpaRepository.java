package com.platinumbench.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.platinumbench.persistence.entity.PromptSetEntity;

public interface PromptSetJpaRepository extends JpaRepository<PromptSetEntity, Long> {
    public Optional<PromptSetEntity> findByName(String name);
}
