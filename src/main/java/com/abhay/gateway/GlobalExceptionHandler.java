package com.abhay.gateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(AccountNotFoundException ex){
        HttpStatus status = HttpStatus.NOT_FOUND;
            ErrorResponse body = new ErrorResponse(
                    Instant.now(), status.value(),status.getReasonPhrase(),  ex.getMessage());
            return ResponseEntity.status(status).body(body);
        }
    }
