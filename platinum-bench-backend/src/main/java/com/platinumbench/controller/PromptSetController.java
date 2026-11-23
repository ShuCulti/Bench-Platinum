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

import com.platinumbench.controller.dto.CreatePromptSetRequestDto;
import com.platinumbench.domain.PromptSet;
import com.platinumbench.logic.PromptSetService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prompt-sets")
public class PromptSetController {
    private final PromptSetService promptSetService;

    public PromptSetController(PromptSetService promptSetService) {
        this.promptSetService = promptSetService;
    }

    @GetMapping
    public ResponseEntity<List<PromptSet>> getAllPromptSets(){
        List<PromptSet> listOfPromptSets = promptSetService.getAllPromptSets();
        return ResponseEntity.ok(listOfPromptSets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<PromptSet>> getPromptSetById(@PathVariable Long id){
        Optional<PromptSet> promptSetById = promptSetService.getPromptSetById(id);

        if (promptSetById.isPresent()){
            return ResponseEntity.ok(promptSetById);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<PromptSet> createPromptSet(@Valid @RequestBody CreatePromptSetRequestDto request) {
        PromptSet promptSetTbc = new PromptSet(
            null,
            request.name(),
            request.description()
        );
        PromptSet created = promptSetService.createPromptSet(promptSetTbc);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromptSet> updatePromptSet(@PathVariable Long id, @Valid @RequestBody CreatePromptSetRequestDto request) {
        PromptSet promptSetTbu = new PromptSet(
            id,
            request.name(),
            request.description()
        );
        PromptSet updated = promptSetService.updatePromptSet(id, promptSetTbu);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePromptSet(@PathVariable Long id){
        promptSetService.deletePromptSet(id);

        return ResponseEntity.noContent().build();
    }
}
