package com.platinumbench.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.platinumbench.persistence.entity.RunConfigEntity;

public interface RunConfigJpaRepository extends JpaRepository<RunConfigEntity, Long> {
}
