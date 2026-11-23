package com.platinumbench.logic;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.platinumbench.domain.PromptSet;
import com.platinumbench.logic.exception.DuplicatePromptSetException;
import com.platinumbench.logic.exception.PromptSetNotFoundException;
import com.platinumbench.persistence.PromptSetRepository;

@Service
public class PromptSetService {
    private final PromptSetRepository promptSetRepository;

    public PromptSetService(PromptSetRepository promptSetRepository) {
        this.promptSetRepository = promptSetRepository;
    }

    public List<PromptSet> getAllPromptSets(){
        return promptSetRepository.getAll();
    }

    public Optional<PromptSet> getPromptSetById(Long id){
        Optional<PromptSet> doesPrompSetExist = promptSetRepository.getById(id);

        if (doesPrompSetExist == null){
            throw new PromptSetNotFoundException(id);
        }

        return promptSetRepository.getById(id);
    }

    public PromptSet createPromptSet(PromptSet promptSet){
        Optional<PromptSet> verifiedPromptSet = promptSetRepository.getByName(promptSet.getName());

        if (verifiedPromptSet.isPresent()){
            throw new DuplicatePromptSetException(promptSet.getName());
        }

        return promptSetRepository.create(promptSet);
    }

    public PromptSet updatePromptSet(Long id, PromptSet promptSet){
        Optional<PromptSet> promptSetById = promptSetRepository.getById(id);

        if (promptSetById.isEmpty()){
            throw new PromptSetNotFoundException(id);
        }

        Optional<PromptSet> promptSetByName = promptSetRepository.getByName(promptSet.getName());
        Long promptSetByNameId = promptSetByName.map(PromptSet :: getId).orElse(null);

        if (promptSetByName.isPresent() && !promptSetByNameId.equals(id)){
            throw new DuplicatePromptSetException(promptSet.getName());
        }

        return promptSetRepository.update(promptSet);
    }

    public void deletePromptSet(Long id){
        Optional<PromptSet> promptSetById = promptSetRepository.getById(id);

        if (promptSetById.isEmpty()){
            throw new PromptSetNotFoundException(id);
        }

        promptSetRepository.delete(id);
    }
}
