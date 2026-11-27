package com.example.resourceallocation.exception;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<?> notFoundOrBadRequest(IllegalArgumentException ex){return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error",ex.getMessage()));}
 @ExceptionHandler(IllegalStateException.class)
 public ResponseEntity<?> conflict(IllegalStateException ex){return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error",ex.getMessage()));}
}
