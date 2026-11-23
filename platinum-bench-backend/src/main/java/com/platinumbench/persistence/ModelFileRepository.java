package com.platinumbench.persistence;

import java.util.List;
import java.util.Optional;

import com.platinumbench.domain.ModelFile;

public interface ModelFileRepository {
    List<ModelFile> getAll();
    Optional<ModelFile> getById(Long id);
    Optional<ModelFile> getBySha256(String sha256);
    ModelFile create(ModelFile modelFile);
    ModelFile update(ModelFile modelFile);
    void delete(Long id);
}
