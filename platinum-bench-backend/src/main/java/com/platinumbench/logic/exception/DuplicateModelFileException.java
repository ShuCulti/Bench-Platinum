package com.platinumbench.logic.exception;

public class DuplicateModelFileException extends RuntimeException{
    public DuplicateModelFileException(String sha256) {
        super("ModelFile with sha256 " + sha256 + " already exists");
    }
}
