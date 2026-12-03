package com.fuib.rutherford.controller;

import com.fuib.rutherford.dto.professor.RequestProfessorDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProfessorController {

    private final ProfessorService professorService;
    private final ProfessorMapper professorMapper;

    public ProfessorController(ProfessorService professorService, ProfessorMapper professorMapper) {
        this.professorService = professorService;
        this.professorMapper = professorMapper;
    }

    @GetMapping("/professors")
    public List<ResponseProfessorDto> getAll() {
        return professorService.findAll();
    }

    @GetMapping("/professors/{id}")
    public List<ResponseProfessorDto> getById(@PathVariable Long id) {
        return professorService.findById(id);
    }

    @PostMapping("/professors")
    @ResponseStatus(HttpStatus.CREATED)
    public List<ResponseProfessorDto> create(@Valid @RequestBody RequestProfessorDto requestProfessorDto) {
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        Long departmentId = requestProfessorDto.departmentId();
        return professorService.create(professor, departmentId);
    }

    @PutMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseProfessorDto> update(@Valid @RequestBody RequestProfessorDto requestProfessorDto, @PathVariable Long id) {
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        Long departmentId = requestProfessorDto.departmentId();
        return professorService.update(professor, departmentId, id);
    }

    @DeleteMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseProfessorDto> delete(@PathVariable Long id) {
        return professorService.delete(id);
    }
}
