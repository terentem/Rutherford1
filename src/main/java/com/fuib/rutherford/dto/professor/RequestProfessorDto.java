package com.fuib.rutherford.dto.professor;

import jakarta.validation.constraints.*;

public record RequestProfessorDto(
        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Pattern(
                regexp = "^[A-Za-z]+(?:[ -][A-Za-z]+)*$",
                message = "Only Latin letters are allowed"
        )
        @Size(max = 50, message = "more then 50 symbols name")
        String name,

        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Email(message = "must be in email format")
        String email,

        @NotNull(message = "Department ID is required")
        @Positive(message = "Department ID must be positive")
        Long departmentId
) {
}
