package com.fuib.rutherford.dto.professor;

public record RequestProfessorDto(
        String name,
        String email,
        Long departmentId
) {
}
