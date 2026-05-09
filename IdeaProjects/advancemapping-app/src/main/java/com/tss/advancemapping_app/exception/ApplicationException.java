package com.tss.advancemapping_app.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApplicationException extends RuntimeException{
    private final String errorCode;
    private final HttpStatus status;

    public ApplicationException(String message , String errorCode, HttpStatus httpStatus){
        super(message);
        this.errorCode = errorCode;
        this.status = httpStatus;
    }

}
