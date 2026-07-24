package com.example.demo.exception;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Value("${app.debug:false}")
    private boolean debugMode;

    @ExceptionHandler(LearnerNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleLearnerNotFound(LearnerNotFoundException ex) {

        List<String> trace = debugMode
                ? Arrays.stream(ex.getStackTrace())
                .map(StackTraceElement::toString)
                .toList()
                : Collections.emptyList();

        ErrorResponseDto errorResponse = new ErrorResponseDto(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                trace
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CohortNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleCohortNotFound(CohortNotFoundException ex) {

        List<String> trace = debugMode
                ? Arrays.stream(ex.getStackTrace())
                .map(StackTraceElement::toString)
                .toList()
                : Collections.emptyList();

        ErrorResponseDto errorResponse = new ErrorResponseDto(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                trace
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleMethodArgumentNotValid(MethodArgumentNotValidException exception){
        Map<String,String> errors = new HashMap<>();
        exception.getBindingResult().getAllErrors().forEach((error)->{
            String errorMessage = error.getDefaultMessage();
            String fieldName =((FieldError) error).getField();
            errors.put(fieldName,errorMessage);
        });
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}