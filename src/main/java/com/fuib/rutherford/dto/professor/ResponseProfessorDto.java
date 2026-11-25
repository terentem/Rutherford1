package com.fuib.rutherford.dto.professor;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fuib.rutherford.entity.Professor;

public record ResponseProfessorDto(
        Long id,
        String name,
        String email,

        @JsonInclude(JsonInclude.Include.NON_NULL)
        String department,

        @JsonInclude(JsonInclude.Include.NON_NULL)
        Long departmentId
       ) {
   }
