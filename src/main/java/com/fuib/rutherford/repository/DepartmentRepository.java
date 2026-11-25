package com.fuib.rutherford.repository;

import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
