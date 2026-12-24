package com.fuib.rutherford.aop.validation;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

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

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<BadRequestDto> handleNoSuchElementException(NoSuchElementException exception) {
        List<ViolationDto> violations = List.of(
                new ViolationDto("id", exception.getMessage()) // або своє повідомлення, наприклад "Department not found"
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BadRequestDto(violations));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<BadRequestDto> handleNoSuchEntityException(EntityNotFoundException exception) {
        List<ViolationDto> violations = List.of(
                new ViolationDto("id", exception.getMessage())
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BadRequestDto(violations));
    }


}
