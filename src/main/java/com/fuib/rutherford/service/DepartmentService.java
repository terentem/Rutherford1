package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            DepartmentMapper departmentMapper
    ) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }

    public List<ResponseDepartmentDto> findById(Long id) {
        return departmentRepository.findById(id)
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }

    public List<ResponseDepartmentDto> findAll() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }

    public List<ResponseDepartmentDto> create(Department department) {
        Department savedDepartment=departmentRepository.save(department);
        ResponseDepartmentDto responseDepartmentDto=departmentMapper.toDto(savedDepartment);
        return List.of(responseDepartmentDto);
    }

    public List<ResponseDepartmentDto> update(Department department, Long id) {
        department.setId(id);
        Department savedDepartment=departmentRepository.save(department);
        ResponseDepartmentDto responseDepartmentDto=departmentMapper.toDto(savedDepartment);
        return List.of(responseDepartmentDto);
    }

    public List<ResponseDepartmentDto> delete(Long id) {
        ResponseDepartmentDto responseDepartmentDto = findById(id).getFirst();
        departmentRepository.deleteById(id);
        return List.of(responseDepartmentDto);
    }

}
