package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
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
}
