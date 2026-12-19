package com.fuib.rutherford.controller;


import com.fuib.rutherford.entity.Professor;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.*;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProfessorControllerTest extends BaseWebMvcTest {

    @Test
    void shouldReturnProfessorById() throws Exception {
        // 1. Given
        Long professorId = 1L;
        Professor professor = fromJsonToEntity("professor-entity", Professor.class);
        String expectedResponse = fromEntityToJson("professor");

        given(professorRepository.findById(professorId)).willReturn(Optional.of(professor));

        // 2. When & Then
        mockMvc.perform(get("/professors/{id}", professorId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedResponse));

        then(professorRepository).should(times(1)).findById(professorId);
    }

    @Test
    void shouldReturnEmptyListWhenFindProfessorByWrongId() throws Exception {
        // 1. Given
        Long professorId = 0L;
        Optional<Professor> expectedRepositoryResponse = Optional.empty();
        String expectedResponse = "[]";

        given(professorRepository.findById(professorId)).willReturn(expectedRepositoryResponse);

        // 2. When & Then
        mockMvc.perform(get("/professors/{id}", professorId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedResponse));

        then(professorRepository).should(times(1)).findById(professorId);
    }

    @Test
    void shouldReturnSavedProfessor() throws Exception {
        // 1. Given:
        String requestJson = fromEntityToJson("post-professor");
        String expectedResponse = fromEntityToJson("professor");

        Professor savedProfessor = fromJsonToEntity("professor-entity", Professor.class);

        given(professorRepository.save(any(Professor.class))).willReturn(savedProfessor);

        // 2. When & Then
        mockMvc.perform(post("/professors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated()) // Перевіряємо HttpStatus.CREATED (201)
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedResponse));

        then(professorRepository).should(times(1)).save(any(Professor.class));
    }

    @Test
    void shouldDeleteProfessorById() throws Exception {
        // 1. Given
        Long professorId = 1L;
        Professor professorFromDb = fromJsonToEntity("professor-entity", Professor.class);
        String expectedResponse = fromEntityToJson("professor");

        given(professorRepository.findById(professorId)).willReturn(Optional.of(professorFromDb));

        // 2. When & Then
        mockMvc.perform(delete("/professors/{id}", professorId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedResponse));

        // Перевіряємо, що спочатку був пошук, а потім — саме видалення з потрібним ID
        then(professorRepository).should(times(1)).findById(professorId);
        then(professorRepository).should(times(1)).deleteById(professorId);
    }

    @Test
    void shouldThrowExceptionWhenDatabaseFailsOnDelete() throws Exception {
        // 1. Given
        Long professorId = 1L;
        Professor professorFromDb = fromJsonToEntity("professor-entity", Professor.class);

        given(professorRepository.findById(professorId)).willReturn(Optional.of(professorFromDb));
        willThrow(new DataIntegrityViolationException("Database error"))
                .given(professorRepository)
                .deleteById(professorId);

        // 2. When & Then
        ServletException exception = assertThrows(ServletException.class, () ->
                mockMvc.perform(delete("/professors/{id}", professorId))
        );
        assertInstanceOf(DataIntegrityViolationException.class, exception.getCause());

        then(professorRepository).should(times(1)).findById(professorId);
        then(professorRepository).should(times(1)).deleteById(professorId);
    }

    @Test
    void shouldThrowExceptionWhenDeleteByWrongId() {
        // 1. Given
        Long wrongId = 999L;
        given(professorRepository.findById(wrongId)).willReturn(Optional.empty());

        // 2. When & Then
        assertThrows(Exception.class, () ->
                mockMvc.perform(delete("/professors/{id}", wrongId))
        );

        then(professorRepository).should().findById(wrongId);
        then(professorRepository).should(never()).deleteById(any());
        then(departmentRepository).shouldHaveNoInteractions();
    }
}
