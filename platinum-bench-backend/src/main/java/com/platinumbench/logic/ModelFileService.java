package com.platinumbench.logic;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.platinumbench.domain.ModelFile;
import com.platinumbench.logic.exception.DuplicateModelFileException;
import com.platinumbench.logic.exception.ModelFileNotFoundException;
import com.platinumbench.logic.exception.ModelNotFoundException;
import com.platinumbench.persistence.ModelRepository;
import com.platinumbench.persistence.ModelFileRepository;

@Service
public class ModelFileService {
    private final ModelFileRepository modelFileRepository;
    private final ModelRepository modelRepository;

    public ModelFileService(ModelFileRepository modelFileRepository, ModelRepository modelRepository) {
        this.modelFileRepository = modelFileRepository;
        this.modelRepository = modelRepository;
    }

    public List<ModelFile> getAllModelFiles(){
        return modelFileRepository.getAll();
    }

    public Optional<ModelFile> getModelFileById(Long id){
        return modelFileRepository.getById(id);
    }

    public ModelFile createModelFile(ModelFile modelFile){
        if (modelRepository.getById(modelFile.getModelId()).isEmpty()){
            throw new ModelNotFoundException(modelFile.getModelId());
        }

        Optional<ModelFile> verifiedModelFile = modelFileRepository.getBySha256(modelFile.getSha256());

        if (verifiedModelFile.isPresent()){
            throw new DuplicateModelFileException(modelFile.getSha256());
        }

        return modelFileRepository.create(modelFile);
    }

    public ModelFile updateModelFile(Long id, ModelFile modelFile){
        Optional<ModelFile> modelFileById = modelFileRepository.getById(id);

        if (modelFileById.isEmpty()){
            throw new ModelFileNotFoundException(id);
        }

        if (modelRepository.getById(modelFile.getModelId()).isEmpty()){
            throw new ModelNotFoundException(modelFile.getModelId());
        }

        Optional<ModelFile> modelFileBySha256 = modelFileRepository.getBySha256(modelFile.getSha256());
        Long modelFileBySha256Id = modelFileBySha256.map(ModelFile :: getId).orElse(null);

        if (modelFileBySha256.isPresent() && !modelFileBySha256Id.equals(id)){
            throw new DuplicateModelFileException(modelFile.getSha256());
        }

        return modelFileRepository.update(modelFile);
    }

    public void deleteModelFile(Long id){
        Optional<ModelFile> modelFileById = modelFileRepository.getById(id);

        if (modelFileById.isEmpty()){
            throw new ModelFileNotFoundException(id);
        }

        modelFileRepository.delete(id);
    }
}
