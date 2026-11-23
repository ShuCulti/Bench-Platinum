package com.platinumbench.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.platinumbench.controller.dto.CreateModelFileRequestDto;
import com.platinumbench.domain.ModelFile;
import com.platinumbench.logic.ModelFileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/model-files")
public class ModelFileController {
    private final ModelFileService modelFileService;

    public ModelFileController(ModelFileService modelFileService) {
        this.modelFileService = modelFileService;
    }

    @GetMapping
    public ResponseEntity<List<ModelFile>> getAllModelFiles(){
        List<ModelFile> listOfModelFiles = modelFileService.getAllModelFiles();
        return ResponseEntity.ok(listOfModelFiles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ModelFile>> getModelFileById(@PathVariable Long id){
        Optional<ModelFile> modelFileById = modelFileService.getModelFileById(id);

        if (modelFileById.isPresent()){
            return ResponseEntity.ok(modelFileById);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ModelFile> createModelFile(@Valid @RequestBody CreateModelFileRequestDto request) {
        ModelFile modelFileTbc = new ModelFile(
            null,
            request.modelId(),
            request.quant(),
            request.sizeBytes(),
            request.sha256()
        );
        ModelFile created = modelFileService.createModelFile(modelFileTbc);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModelFile> updateModelFile(@PathVariable Long id, @Valid @RequestBody CreateModelFileRequestDto request) {
        ModelFile modelFileTbu = new ModelFile(
            id,
            request.modelId(),
            request.quant(),
            request.sizeBytes(),
            request.sha256()
        );
        ModelFile updated = modelFileService.updateModelFile(id, modelFileTbu);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModelFile(@PathVariable Long id){
        modelFileService.deleteModelFile(id);

        return ResponseEntity.noContent().build();
    }
}
