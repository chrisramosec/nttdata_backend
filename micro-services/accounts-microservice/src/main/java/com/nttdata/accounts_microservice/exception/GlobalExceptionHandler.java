package com.nttdata.accounts_microservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AvailableBalanceException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String,Object> balance(Exception ex){
        return Map.of("error", ex.getMessage());
    }
}