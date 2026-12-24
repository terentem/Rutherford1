package com.fuib.rutherford.dto.department;

import jakarta.validation.constraints.*;

public record DepartmentDto(
        @NotNull
        @Positive
        Long id,

        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Size(max = 50, message = "more then 50 symbols name")
        String name,

        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Size(max = 50, message = "more then 50 symbols name")
        String building

) {
}
