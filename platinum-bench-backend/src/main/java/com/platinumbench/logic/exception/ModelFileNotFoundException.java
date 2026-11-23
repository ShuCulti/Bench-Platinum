package com.platinumbench.logic.exception;

public class ModelFileNotFoundException extends RuntimeException{
    public ModelFileNotFoundException(Long id) {
        super("ModelFile with id " + id + " not found");
    }
}
