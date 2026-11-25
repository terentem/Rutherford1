package com.fuib.rutherford.controller;

import com.fuib.rutherford.dto.professor.RequestProfessorDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.service.ProfessorService;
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

    @GetMapping("/")
    public String hello() {
        return "Hi, from Rutherford Spring";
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
    public List<ResponseProfessorDto> create(@RequestBody RequestProfessorDto requestProfessorDto) {
        System.out.println("Hi, from POST/professors");
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        Long departmentId = requestProfessorDto.departmentId();
        return professorService.create(professor, departmentId);
    }

    @PutMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseProfessorDto> update(@RequestBody RequestProfessorDto requestProfessorDto, @PathVariable Long id) {
        System.out.println("Hi, from PUT/professors");
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        Long departmentId = requestProfessorDto.departmentId();
        return professorService.update(professor, departmentId, id);
    }

    @DeleteMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public List<ResponseProfessorDto> delete(@PathVariable Long id) {
        System.out.println("Hi, from DELETE/professors");
        return professorService.delete(id);
    }
}
