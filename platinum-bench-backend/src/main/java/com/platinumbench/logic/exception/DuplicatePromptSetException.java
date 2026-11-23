package com.platinumbench.logic.exception;

public class DuplicatePromptSetException extends RuntimeException{
    public DuplicatePromptSetException(String name) {
        super("PromptSet with name " + name + " already exists");
    }
}
