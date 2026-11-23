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

import com.platinumbench.controller.dto.CreatePromptRequestDto;
import com.platinumbench.domain.Prompt;
import com.platinumbench.logic.PromptService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prompts")
public class PromptController {
    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    @GetMapping
    public ResponseEntity<List<Prompt>> getAllPrompts(){
        List<Prompt> listOfPrompts = promptService.getAllPrompts();
        return ResponseEntity.ok(listOfPrompts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Prompt>> getPromptById(@PathVariable Long id){
        Optional<Prompt> promptById = promptService.getPromptById(id);

        if (promptById.isPresent()){
            return ResponseEntity.ok(promptById);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Prompt> createPrompt(@Valid @RequestBody CreatePromptRequestDto request) {
        Prompt promptTbc = new Prompt(
            null,
            request.promptText(),
            request.expectedAnswer()
        );
        Prompt created = promptService.createPrompt(promptTbc);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prompt> updatePrompt(@PathVariable Long id, @Valid @RequestBody CreatePromptRequestDto request) {
        Prompt promptTbu = new Prompt(
            id,
            request.promptText(),
            request.expectedAnswer()
        );
        Prompt updated = promptService.updatePrompt(id, promptTbu);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrompt(@PathVariable Long id){
        promptService.deletePrompt(id);

        return ResponseEntity.noContent().build();
    }
}
