package com.example.lostAndFound.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class ItemNotFoundException extends RuntimeException{
    public ItemNotFoundException(String message){
        super(message);
    }
}
