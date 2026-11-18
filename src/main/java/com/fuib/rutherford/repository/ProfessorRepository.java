package com.fuib.rutherford.repository;

import com.fuib.rutherford.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository
        extends JpaRepository<Professor, Long> {
}
