package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.department.ResponseDepartmentDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.DepartmentMapper;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.repository.ProfessorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;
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

    public ResponseProfessorDto create(Professor professor) {
        Long departmentId=professor.getDepartment().getId();
        List<ResponseDepartmentDto> responseDepartmentDto = departmentService.findById(departmentId);
        if (responseDepartmentDto.isEmpty()) {
            throw new EntityNotFoundException("departmentId {"+departmentId+"} wasn't found");
        }
        Professor savedProfessor = professorRepository.save(professor);
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        return responseProfessorDto;
    }

    public ResponseProfessorDto update(Professor professor, Long professorId) {
        if(findById(professorId).isEmpty()){
            throw new EntityNotFoundException("professorId {"+professorId+"} wasn't found");
        }
        Long departmentId=professor.getDepartment().getId();
        List<ResponseDepartmentDto> responseDepartmentDto = departmentService.findById(departmentId);
        if (responseDepartmentDto.isEmpty()) {
            throw new EntityNotFoundException("departmentId {"+departmentId+"} wasn't found");
        }
        professor.setId(professorId);
        Professor savedProfessor = professorRepository.save(professor);
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        return responseProfessorDto;
    }

    public ResponseProfessorDto delete(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("professorId {" + id + "} wasn't found"));

        ResponseProfessorDto responseProfessorDto = professorMapper.toDto(professor); // ваш метод мапінгу
        professorRepository.deleteById(id);
        return responseProfessorDto;
    }
}
