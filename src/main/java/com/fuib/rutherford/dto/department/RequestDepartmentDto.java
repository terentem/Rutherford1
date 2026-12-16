package com.fuib.rutherford.dto.department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RequestDepartmentDto(

        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Pattern(regexp = "^[A-Za-z]+(?:[ -][A-Za-z]+)*$", message = "Only Latin letters are allowed")
        @Size(max = 50, message = "more then 50 symbols name")
        String name,

        @NotEmpty(message = "must not be empty")
        @NotBlank(message = "must not be blank")
        @Pattern(regexp = "^[A-Za-z]+(?:[ -][A-Za-z]+)*$", message = "Only Latin letters are allowed")
        @Size(max = 50, message = "more then 50 symbols name")
        String building
) {
}
