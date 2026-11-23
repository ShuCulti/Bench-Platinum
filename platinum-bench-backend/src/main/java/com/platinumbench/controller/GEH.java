package com.platinumbench.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.platinumbench.logic.exception.DuplicateEngineException;
import com.platinumbench.logic.exception.DuplicateModelException;
import com.platinumbench.logic.exception.DuplicateModelFileException;
import com.platinumbench.logic.exception.DuplicatePromptSetException;
import com.platinumbench.logic.exception.EngineNotFoundException;
import com.platinumbench.logic.exception.ModelFileNotFoundException;
import com.platinumbench.logic.exception.ModelNotFoundException;
import com.platinumbench.logic.exception.PromptNotFoundException;
import com.platinumbench.logic.exception.PromptSetNotFoundException;
import com.platinumbench.logic.exception.RunConfigNotFoundException;

@RestControllerAdvice 
public class GEH {
    //Model
    @ExceptionHandler(DuplicateModelException.class)
    public ProblemDetail handleDuplicateModel(DuplicateModelException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(ModelNotFoundException.class)
    public ProblemDetail handleModelNotFound(ModelNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    //Engine
    @ExceptionHandler(DuplicateEngineException.class)
    public ProblemDetail handleDuplicateEngine(DuplicateEngineException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(EngineNotFoundException.class)
    public ProblemDetail handleEngineNotFound(EngineNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    //PromptSet
    @ExceptionHandler(DuplicatePromptSetException.class)
    public ProblemDetail handleDuplicatePromptSet(DuplicatePromptSetException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }
    
    @ExceptionHandler(PromptSetNotFoundException.class)
    public ProblemDetail handlePromptSetNotFound(PromptSetNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    //RunConfig
    @ExceptionHandler(RunConfigNotFoundException.class)
    public ProblemDetail handleRunConfigNotFound(RunConfigNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    //Prompt
    @ExceptionHandler(PromptNotFoundException.class)
    public ProblemDetail handlePromptNotFound(PromptNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    //ModelFile
    @ExceptionHandler(DuplicateModelFileException.class)
    public ProblemDetail handleDuplicateModelFile(DuplicateModelFileException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(ModelFileNotFoundException.class)
    public ProblemDetail handleModelFileNotFound(ModelFileNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}
