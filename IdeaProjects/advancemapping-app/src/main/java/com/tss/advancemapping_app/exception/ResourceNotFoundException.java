package com.tss.advancemapping_app.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApplicationException{
    public ResourceNotFoundException(String resource , Object identifier){
        super(resource + " Not Found : " + identifier, "RESOURCE_NOT_FOUND" , HttpStatus.NOT_FOUND);
    }
}
