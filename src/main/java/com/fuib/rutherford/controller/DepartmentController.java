package com.fuib.rutherford.controller;

import com.fuib.rutherford.dto.ResponseWrapperDto;
import com.fuib.rutherford.dto.department.RequestDepartmentDto;
import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    private final DepartmentMapper departmentMapper;

    @GetMapping("/departments")
    public ResponseWrapperDto<ResponseDepartmentDto> getAll() {
        return new ResponseWrapperDto<>(departmentService.findAll());
    }

    @GetMapping("/departments/{id}")
    public ResponseWrapperDto<ResponseDepartmentDto> getById(@PathVariable Long id) {
        return new ResponseWrapperDto<>(departmentService.findById(id));
    }

    @PostMapping("/departments")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseWrapperDto<ResponseDepartmentDto> create(@Valid @RequestBody RequestDepartmentDto requestDepartmentDto) {
        Department department = departmentMapper.toEntity(requestDepartmentDto);
        return new ResponseWrapperDto<>(departmentService.create(department));
    }

    @PutMapping("/departments/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseWrapperDto<ResponseDepartmentDto> update(@Valid @RequestBody RequestDepartmentDto requestDepartmentDto, @PathVariable Long id) {
        Department department = departmentMapper.toEntity(requestDepartmentDto);
        return new ResponseWrapperDto<>(departmentService.update(department, id));
    }

    @DeleteMapping("/departments/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseWrapperDto<ResponseDepartmentDto> delete(@PathVariable Long id) {
        return new ResponseWrapperDto<>(departmentService.delete(id));
    }
}
