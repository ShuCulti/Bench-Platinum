package com.platinumbench.persistence;

import java.util.List;
import java.util.Optional;

import com.platinumbench.domain.RunConfig;

public interface RunConfigRepository {
    List<RunConfig> getAll();
    Optional<RunConfig> getById(Long id);
    RunConfig create(RunConfig runConfig);
    RunConfig update(RunConfig runConfig);
    void delete(Long id);
}
