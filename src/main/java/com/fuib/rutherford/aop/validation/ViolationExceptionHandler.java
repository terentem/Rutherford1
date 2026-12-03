package com.fuib.rutherford.aop.validation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class ViolationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BadRequestDto> responseEntity(
            MethodArgumentNotValidException exception
    ) {
        List<ViolationDto> violations =
                exception.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error -> new ViolationDto(
                                error.getField(),
                                error.getDefaultMessage()
                        ))
                        .toList();

        return ResponseEntity
                .badRequest()
                .body(new BadRequestDto(violations));
    }
}
