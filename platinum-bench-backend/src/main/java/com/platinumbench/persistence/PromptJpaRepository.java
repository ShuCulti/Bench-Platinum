package com.platinumbench.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import com.platinumbench.persistence.entity.PromptEntity;

public interface PromptJpaRepository extends JpaRepository<PromptEntity, Long> {
}
