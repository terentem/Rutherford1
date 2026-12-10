package com.fuib.rutherford.controller;

import com.fuib.rutherford.dto.department.RequestDepartmentDto;
import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    private final DepartmentMapper departmentMapper;

    @GetMapping("/departments")
    public List<ResponseDepartmentDto> getAll() {
        return departmentService.findAll();
    }

    @GetMapping("/departments/{id}")
    public List<ResponseDepartmentDto> getById(@PathVariable Long id) {
        return departmentService.findById(id);
    }

    @PostMapping("/departments")
    @ResponseStatus(HttpStatus.CREATED)
    public List<ResponseDepartmentDto> create(@Valid @RequestBody RequestDepartmentDto requestDepartmentDto) {
        Department department = departmentMapper.toEntity(requestDepartmentDto);
        return departmentService.create(department);
    }

    @PutMapping("/departments/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseDepartmentDto> update(@Valid @RequestBody RequestDepartmentDto requestDepartmentDto, @PathVariable Long id) {
        Department department = departmentMapper.toEntity(requestDepartmentDto);
        return departmentService.update(department, id);
    }

    @DeleteMapping("/departments/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseDepartmentDto> delete(@PathVariable Long id) {
        return departmentService.delete(id);
    }
}
