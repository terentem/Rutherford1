package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.repository.DepartmentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public List<ResponseDepartmentDto> findById(Long id) {
        return departmentRepository.findById(id)
                .map(department -> List.of(departmentMapper.toDto(department)))
                .orElseGet(List::of);
    }

    public List<ResponseDepartmentDto> findAll() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }

    public ResponseDepartmentDto create(Department department) {
        Department savedDepartment = departmentRepository.save(department);
        ResponseDepartmentDto responseDepartmentDto = departmentMapper.toDto(savedDepartment);
        return responseDepartmentDto;
    }

    public ResponseDepartmentDto update(Department department, Long id) {
        if (findById(id).isEmpty()) {
            throw new EntityNotFoundException("departmentId {" + id + "} wasn't found");
        }
        department.setId(id);
        Department savedDepartment = departmentRepository.save(department);
        ResponseDepartmentDto responseDepartmentDto = departmentMapper.toDto(savedDepartment);
        return responseDepartmentDto;
    }

    public ResponseDepartmentDto delete(Long id) {
        if (findById(id).isEmpty()) {
            throw new EntityNotFoundException("departmentId {" + id + "} wasn't found");
        }
        ResponseDepartmentDto responseDepartmentDto = findById(id).getFirst();
        departmentRepository.deleteById(id);
        return responseDepartmentDto;
    }
}
