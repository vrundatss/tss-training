package com.tss.spring_security.exception;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


public class AccountException extends Exception{

    private final String message;
    public String getMessage(){
        return message;
    }

    public AccountException(String message) {
        this.message = message;
    }
}
