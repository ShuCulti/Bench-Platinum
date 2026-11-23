package com.platinumbench.logic.exception;

public class PromptSetNotFoundException extends RuntimeException{
    public PromptSetNotFoundException(Long id) {
        super("PromptSet with id " + id + " not found");
    }
}
