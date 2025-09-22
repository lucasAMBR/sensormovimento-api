package com.example.trabalhoFeichas.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.example.trabalhoFeichas.dtos.response.ApiResponse;
import com.example.trabalhoFeichas.exceptions.custom.IncorrectLoginException;
import com.example.trabalhoFeichas.exceptions.custom.ResourceNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    //Exceção para login incorreto
    @ExceptionHandler(IncorrectLoginException.class)
    public ResponseEntity<ApiResponse<Object>> handleIncorrectLoginException(IncorrectLoginException ex, WebRequest request){
        ApiResponse<Object> response = ApiResponse.error(ex.getMessage());
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleUserNotFoundException(ResourceNotFoundException ex, WebRequest request){
        ApiResponse<Object> response = ApiResponse.error(ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Tratos os erros genericos não tratados anteriormente (vulgo fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex, WebRequest request){
        ApiResponse<Object> response = ApiResponse.error("Ocorreu um erro interno inesperado");

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
