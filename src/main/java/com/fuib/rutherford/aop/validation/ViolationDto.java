package com.fuib.rutherford.aop.validation;

public record ViolationDto(
         String field,
         String message
) {
}
