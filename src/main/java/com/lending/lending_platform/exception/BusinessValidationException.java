package com.lending.lending_platform.exception;

public class BusinessValidationException extends RuntimeException{

    public BusinessValidationException(String message) {
        super(message);
    }
}
