package com.platinumbench.logic.exception;

public class PromptNotFoundException extends RuntimeException{
    public PromptNotFoundException(Long id) {
        super("Prompt with id " + id + " not found");
    }
}
