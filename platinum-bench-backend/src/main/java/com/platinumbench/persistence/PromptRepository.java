package com.platinumbench.persistence;

import java.util.List;
import java.util.Optional;

import com.platinumbench.domain.Prompt;

public interface PromptRepository {
    List<Prompt> getAll();
    Optional<Prompt> getById(Long id);
    Prompt create(Prompt prompt);
    Prompt update(Prompt prompt);
    void delete(Long id);
}
