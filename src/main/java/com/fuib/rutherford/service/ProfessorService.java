package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.repository.DepartmentRepository;
import com.fuib.rutherford.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;
    private final DepartmentRepository departmentRepository;
    private final ProfessorJdbcRepository professorJdbcRepository;
    private final DepartmentService departmentService;
    private final DepartmentMapper departmentMapper;

    public List<ResponseProfessorDto> findAll() {
        return professorRepository.findAll()
                .stream()
                .map(professorMapper::toDto)
                .toList();
    }

    public List<ResponseProfessorDto> findById(Long id) {
        return professorRepository.findById(id)
                .stream()
                .map(professorMapper::toDto)
                .toList();
    }

    public List<ResponseProfessorDto> create(Professor professor, Long departmentId) {
        ResponseDepartmentDto responseDepartmentDto = departmentService.findById(departmentId).getFirst();
        Department department = departmentMapper.toEntity(responseDepartmentDto);
        professor.setDepartment(department);
        Professor savedProfessor = professorRepository.save(professor);
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        return List.of(responseProfessorDto);
    }

    public List<ResponseProfessorDto> update(Professor professor, Long departmentId, Long professorId) {
        ResponseDepartmentDto responseDepartmentDto = departmentService.findById(departmentId).getFirst();
        Department department = departmentMapper.toEntity(responseDepartmentDto);
        professor.setDepartment(department);
        professor.setId(professorId);
        Professor savedProfessor = professorRepository.save(professor);
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        return List.of(responseProfessorDto);
    }

    public List<ResponseProfessorDto> delete(Long id) {
        ResponseProfessorDto responseProfessorDto = findById(id).getFirst();
        professorRepository.deleteById(id);
        return List.of(responseProfessorDto);
    }
}
