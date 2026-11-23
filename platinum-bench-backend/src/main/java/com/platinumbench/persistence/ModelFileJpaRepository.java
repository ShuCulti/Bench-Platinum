package com.platinumbench.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.platinumbench.persistence.entity.ModelFileEntity;

public interface ModelFileJpaRepository extends JpaRepository<ModelFileEntity, Long> {
    public Optional<ModelFileEntity> findBySha256(String sha256);
}
