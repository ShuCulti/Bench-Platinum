package com.platinumbench.logic.exception;

public class RunConfigNotFoundException extends RuntimeException{
    public RunConfigNotFoundException(Long id) {
        super("RunConfig with id " + id + " not found");
    }
}
