package com.fuib.rutherford.mapper;

import com.fuib.rutherford.dto.department.DepartmentDto;
import com.fuib.rutherford.dto.professor.RequestProfessorDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ProfessorMapper {

    @Mapping(
            source = "department.name",
            target = "department"
    )
    @Mapping(
            target = "departmentId", ignore = true
    )
    ResponseProfessorDto toDto(Professor professor);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", source = "department")
    Professor toEntity(RequestProfessorDto request);

    Department toDepartment(DepartmentDto dto);

    @Mapping(source = "department.name",
            target = "department")
    @Mapping(source = "department.id",
            target = "departmentId")
    ResponseProfessorDto toDtoWithDepartmentId(Professor professor);

}
