package com.example.ai_service.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import feign.FeignException;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.stream.Collectors;

public class GlobalExceptionHandler {
    private static final Logger log= LoggerFactory.getLogger(GlobalExceptionHandler.class);
    //1) Validation Errors (@Valid on DTO's)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ){
        String message= ex.getBindingResult()
                        .getFieldErrors()
                        .stream().map(this::formatFieldError).collect(Collectors.joining("; "));
        ErrorResponse body= new ErrorResponse(
                Instant.now()
                , HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                message,
                request.getRequestURI());
        return ResponseEntity.badRequest().body(body);
    }
    private String formatFieldError(FieldError fe){
        return fe.getField()+" "+ fe.getDefaultMessage();
    }
    // 2) Feign client errors (calling ai-service)
@ExceptionHandler(FeignException.class)

}
