package com.lending.lending_platform.exception;

public class UserAlreadyExistsException extends  RuntimeException{

    public UserAlreadyExistsException(
            String message
    ){
        super(message);
    }

}
