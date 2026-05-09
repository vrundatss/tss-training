package com.tss.spring_security.exception;

import org.springframework.http.HttpStatus;

public class UserApiException extends ApplicationException{
    public UserApiException(String resource , Object identifier){
        super(resource + " Not Found : " + identifier, "BAD_REQUEST" , HttpStatus.BAD_REQUEST);
    }
}
