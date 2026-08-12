package com.lending.lending_platform.exception;

public class RefreshTokenExpiredException extends  RuntimeException{

    public RefreshTokenExpiredException() {
        super("Refresh Token Expired");
    }

}
