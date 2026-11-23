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

import com.platinumbench.controller.dto.CreateRunConfigRequestDto;
import com.platinumbench.domain.RunConfig;
import com.platinumbench.logic.RunConfigService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/run-configs")
public class RunConfigController {
    private final RunConfigService runConfigService;

    public RunConfigController(RunConfigService runConfigService) {
        this.runConfigService = runConfigService;
    }

    @GetMapping
    public ResponseEntity<List<RunConfig>> getAllRunConfigs(){
        List<RunConfig> listOfRunConfigs = runConfigService.getAllRunConfigs();
        return ResponseEntity.ok(listOfRunConfigs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<RunConfig>> getRunConfigById(@PathVariable Long id){
        Optional<RunConfig> runConfigById = runConfigService.getRunConfigById(id);

        if (runConfigById.isPresent()){
            return ResponseEntity.ok(runConfigById);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<RunConfig> createRunConfig(@Valid @RequestBody CreateRunConfigRequestDto request) {
        RunConfig runConfigTbc = new RunConfig(
            null,
            request.ngpuLayers(),
            request.ctxSize(),
            request.batchSize(),
            request.flashAttn(),
            request.threads()
        );
        RunConfig created = runConfigService.createRunConfig(runConfigTbc);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RunConfig> updateRunConfig(@PathVariable Long id, @Valid @RequestBody CreateRunConfigRequestDto request) {
        RunConfig runConfigTbu = new RunConfig(
            id,
            request.ngpuLayers(),
            request.ctxSize(),
            request.batchSize(),
            request.flashAttn(),
            request.threads()
        );
        RunConfig updated = runConfigService.updateRunConfig(id, runConfigTbu);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRunConfig(@PathVariable Long id){
        runConfigService.deleteRunConfig(id);

        return ResponseEntity.noContent().build();
    }
}
