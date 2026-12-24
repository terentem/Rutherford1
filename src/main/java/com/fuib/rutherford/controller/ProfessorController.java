package com.fuib.rutherford.controller;

import com.fuib.rutherford.dto.ResponseWrapperDto;
import com.fuib.rutherford.dto.professor.RequestProfessorDto;
import com.fuib.rutherford.dto.professor.ResponseProfessorDto;
import com.fuib.rutherford.entity.Professor;
import com.fuib.rutherford.mapper.ProfessorMapper;
import com.fuib.rutherford.service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;
    private final ProfessorMapper professorMapper;

    @GetMapping("/professors")
    public ResponseWrapperDto<ResponseProfessorDto> getAll() {
        return new ResponseWrapperDto<>(professorService.findAll());
    }

    @GetMapping("/professors/{id}")
    public ResponseWrapperDto<ResponseProfessorDto> getById(@PathVariable Long id) {
        return new ResponseWrapperDto<>(professorService.findById(id));
    }

    @PostMapping("/professors")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseWrapperDto<ResponseProfessorDto> create(@Valid @RequestBody RequestProfessorDto requestProfessorDto) {
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        return new ResponseWrapperDto<>(professorService.create(professor));
    }

    @PutMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseWrapperDto<ResponseProfessorDto> update(@Valid @RequestBody RequestProfessorDto requestProfessorDto, @PathVariable Long id) {
        Professor professor = professorMapper.toEntity(requestProfessorDto);
        return new ResponseWrapperDto<>(professorService.update(professor, id));
    }

    @DeleteMapping("/professors/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseWrapperDto<ResponseProfessorDto> delete(@PathVariable Long id) {
        return new ResponseWrapperDto<>(professorService.delete(id));
    }
}
