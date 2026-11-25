package com.fuib.rutherford.service;

import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.repository.DepartmentRepository;
import com.fuib.rutherford.repository.ProfessorJdbcRepository;
import com.fuib.rutherford.repository.ProfessorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;
    private final DepartmentRepository departmentRepository;
    private final ProfessorJdbcRepository professorJdbcRepository;


    public ProfessorService(
            ProfessorRepository professorRepository,
            ProfessorMapper professorMapper,
            DepartmentRepository departmentRepository,
            ProfessorJdbcRepository professorJdbcRepository
    ) {
        this.professorRepository = professorRepository;
        this.professorMapper = professorMapper;
        this.departmentRepository = departmentRepository;
        this.professorJdbcRepository = professorJdbcRepository;
    }

    @Transactional(readOnly = true)
    public List<ResponseProfessorDto> findAll() {
        return professorRepository.findAll()
                .stream()
                .map(professorMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseProfessorDto> findById(Long id) {
        return professorRepository.findById(id)
                .stream()
                .map(professorMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = false)
    public List<ResponseProfessorDto> create(Professor professor, Long departmentId) {
        System.out.println("Hi from POST->service->create");
        //треба пересвідчитись, що в таблиці departments є id з номером departmentId з httpRequest
        Department department = departmentRepository
                .findById(departmentId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Department not found: " + departmentId
                        )
                );
        professor.setDepartment(department);
        Professor savedProfessor = professorJdbcRepository.insertProfessor(professor);
        System.out.println("savedProfessor=" + savedProfessor.toString());
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        System.out.println("responseProfessorDto=" + responseProfessorDto.id() + "," + responseProfessorDto.name());
        return List.of(responseProfessorDto);
    }

    @Transactional(readOnly = false)
    public List<ResponseProfessorDto> update(Professor professor, Long departmentId, Long professorId) {
        System.out.println("Hi from PUT->service->update");
        //треба пересвідчитись, що в таблиці departments є id з номером departmentId з httpRequest
        Department department = departmentRepository
                .findById(departmentId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Department not found: " + departmentId
                        )
                );
        professor.setDepartment(department);
        professor.setId(professorId);
        Professor savedProfessor = professorJdbcRepository.updateProfessor(professor);
        System.out.println("savedProfessor=" + savedProfessor.toString());
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        System.out.println("responseProfessorDto=" + responseProfessorDto.id() + "," + responseProfessorDto.name());
        return List.of(responseProfessorDto);
    }

    @Transactional(readOnly = false)
    public List<ResponseProfessorDto> delete(Long professorId) {
        System.out.println("Hi from DELETE->service->update");
        //треба пересвідчитись, що в таблиці departments є id з номером departmentId з httpRequest

        Professor savedProfessor = professorJdbcRepository.deleteProfessor(professorId);
        System.out.println("savedProfessor=" + savedProfessor.toString());
        ResponseProfessorDto responseProfessorDto = professorMapper.toDtoWithDepartmentId(savedProfessor);
        System.out.println("responseProfessorDto=" + responseProfessorDto.id() + "," + responseProfessorDto.name());
        return List.of(responseProfessorDto);
    }
}
