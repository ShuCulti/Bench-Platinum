package com.platinumbench.logic;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.platinumbench.domain.RunConfig;
import com.platinumbench.logic.exception.RunConfigNotFoundException;
import com.platinumbench.persistence.RunConfigRepository;

@Service
public class RunConfigService {
    private final RunConfigRepository runConfigRepository;

    public RunConfigService(RunConfigRepository runConfigRepository) {
        this.runConfigRepository = runConfigRepository;
    }

    public List<RunConfig> getAllRunConfigs(){
        return runConfigRepository.getAll();
    }

    public Optional<RunConfig> getRunConfigById(Long id){
        return runConfigRepository.getById(id);
    }

    public RunConfig createRunConfig(RunConfig runConfig){
        return runConfigRepository.create(runConfig);
    }

    public RunConfig updateRunConfig(Long id, RunConfig runConfig){
        Optional<RunConfig> runConfigById = runConfigRepository.getById(id);

        if (runConfigById.isEmpty()){
            throw new RunConfigNotFoundException(id);
        }

        return runConfigRepository.update(runConfig);
    }

    public void deleteRunConfig(Long id){
        Optional<RunConfig> runConfigById = runConfigRepository.getById(id);

        if (runConfigById.isEmpty()){
            throw new RunConfigNotFoundException(id);
        }

        runConfigRepository.delete(id);
    }
}
