package com.example.trabalhoFeichas.exceptions.custom;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class IncorrectLoginException extends RuntimeException {
    public IncorrectLoginException(String message){
        super(message);
    }
}
