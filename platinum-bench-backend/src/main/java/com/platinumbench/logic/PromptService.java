package com.platinumbench.logic;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.platinumbench.domain.Prompt;
import com.platinumbench.logic.exception.PromptNotFoundException;
import com.platinumbench.persistence.PromptRepository;

@Service
public class PromptService {
    private final PromptRepository promptRepository;

    public PromptService(PromptRepository promptRepository) {
        this.promptRepository = promptRepository;
    }

    public List<Prompt> getAllPrompts(){
        return promptRepository.getAll();
    }

    public Optional<Prompt> getPromptById(Long id){
        return promptRepository.getById(id);
    }

    public Prompt createPrompt(Prompt prompt){
        return promptRepository.create(prompt);
    }

    public Prompt updatePrompt(Long id, Prompt prompt){
        Optional<Prompt> promptById = promptRepository.getById(id);

        if (promptById.isEmpty()){
            throw new PromptNotFoundException(id);
        }

        return promptRepository.update(prompt);
    }

    public void deletePrompt(Long id){
        Optional<Prompt> promptById = promptRepository.getById(id);

        if (promptById.isEmpty()){
            throw new PromptNotFoundException(id);
        }

        promptRepository.delete(id);
    }
}
