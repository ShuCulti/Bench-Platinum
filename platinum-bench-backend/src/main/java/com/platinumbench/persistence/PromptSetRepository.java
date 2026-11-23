package com.platinumbench.persistence;

import java.util.List;
import java.util.Optional;

import com.platinumbench.domain.PromptSet;

public interface PromptSetRepository {
    List<PromptSet> getAll();
    Optional<PromptSet> getById(Long id);
    Optional<PromptSet> getByName(String name);
    PromptSet create(PromptSet promptSet);
    PromptSet update(PromptSet promptSet);
    void delete(Long id);
}
