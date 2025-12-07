package com.example.demo;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
//	@ExceptionHandler(ResourceNotFoundException.class)
//	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, WebRequest request){
//		
//		ErrorResponse error = new ErrorResponse(
//				LocalDateTime.now(),
//				ex.getMessage(),
//				request.getDescription(false)
//				);
//		
//		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
//	}
//	
//	@ExceptionHandler(Exception.class)
//	public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex, WebRequest request){
//		
//		ErrorResponse error = new ErrorResponse(
//				LocalDateTime.now(),
//				ex.getMessage(),
//				request.getDescription(false)
//				);
//		
//		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
	
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}
