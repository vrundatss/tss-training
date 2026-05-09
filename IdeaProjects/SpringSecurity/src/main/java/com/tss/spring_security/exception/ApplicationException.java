package com.tss.spring_security.exception;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@Data
public class ApplicationException extends RuntimeException{
    private final String errorCode;
    private final HttpStatus status;

    public ApplicationException(String message , String errorCode, HttpStatus httpStatus){
        super(message);
        this.errorCode = errorCode;
        this.status = httpStatus;
    }

}
