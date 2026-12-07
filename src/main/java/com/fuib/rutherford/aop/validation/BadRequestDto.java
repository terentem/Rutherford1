package com.fuib.rutherford.aop.validation;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@RequiredArgsConstructor
@JsonPropertyOrder({"type", "status", "title", "violations"})
public class BadRequestDto {
    public final String type = "https://zalando.github.io/problem/constraint-violation";
    public final int status = 400;
    public final String title = "Constraint Violation";
    public List<ViolationDto> violations;


    public BadRequestDto(List<ViolationDto> violations) {
        this.violations = violations;
    }
}

