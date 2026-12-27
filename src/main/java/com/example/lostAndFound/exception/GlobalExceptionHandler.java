package com.example.lostAndFound.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity handleItemNotFound(ItemNotFoundException ex){
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);

    }
    @ExceptionHandler
    public ResponseEntity handleDuplicateEmail(DuplicateEmailException ex){
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("status",HttpStatus.CONFLICT.value());
        body.put("message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler
    public ResponseEntity handleUserNotFound(UserNotFoundException ex){
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("message",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler
    public ResponseEntity handleAccessDenied (AccessDeniedException ex){
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status",HttpStatus.FORBIDDEN.value());
        body.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(body);
    }
}
