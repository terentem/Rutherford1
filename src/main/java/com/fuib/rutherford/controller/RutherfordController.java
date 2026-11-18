package com.fuib.rutherford.controller;

import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.repository.ProfessorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RutherfordController {

    private final ProfessorRepository professorRepository;

    public RutherfordController(
            ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @GetMapping("/")
    public String hello() {
        return "Hi, from Rutherford Spring";
    }

    @GetMapping("/professors")
    public List<Professor> getAllProfessors() {
        return professorRepository.findAll();
    }
}
