package com.fuib.rutherford.mapper;

import com.fuib.rutherford.dto.department.RequestDepartmentDto;
import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.dto.professor.RequestProfessorDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    ResponseDepartmentDto toDto(Department department);
    Department toEntity(RequestDepartmentDto request);
    Department toResponseEntity(ResponseDepartmentDto response);
}
