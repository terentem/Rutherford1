package com.fuib.rutherford.repository;

import com.fuib.rutherford.entity.Department;
import com.fuib.rutherford.entity.Professor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProfessorJdbcRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public ProfessorJdbcRepository(
            NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Professor insertProfessor(Professor professor) {

        String sql = """
                INSERT INTO professors (name, email, department_id)
                VALUES (:name, :email, :departmentId)
                RETURNING id, name, email, department_id
                """;

        MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("name", professor.getName())
                .addValue("email", professor.getEmail())
                .addValue("departmentId", professor.getDepartment().getId());

        return jdbcTemplate.queryForObject(
                sql,
                parameters,
                (rs, rowNum) -> {
                    Department department = new Department();
                    department.setId(rs.getLong("department_id"));
                    return new Professor(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            department
                    );
                }
        );
    }

    public Professor updateProfessor(Professor professor) {

        String sql = """
        UPDATE professors
        SET name = :name,
            email = :email,
            department_id = :departmentId
        WHERE id = :id
        RETURNING id, name, email, department_id
        """;

        MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("id", professor.getId())
                .addValue("name", professor.getName())
                .addValue("email", professor.getEmail())
                .addValue("departmentId", professor.getDepartment().getId());

        return jdbcTemplate.queryForObject(
                sql,
                parameters,
                (rs, rowNum) -> {
                    Department department = new Department();
                    department.setId(rs.getLong("department_id"));
                    return new Professor(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            department
                    );
                }
        );
    }
    public Professor deleteProfessor(Long id) {
        String sql = """
                DELETE FROM professors
                WHERE id = :id
                RETURNING id, name, email, department_id
                """;
        MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("id", id);
        return jdbcTemplate.queryForObject(
                sql,
                parameters,
                (rs, rowNum) -> {
                    return new Professor(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                }
        );
    }
}

