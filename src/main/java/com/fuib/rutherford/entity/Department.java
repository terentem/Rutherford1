package com.fuib.rutherford.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(
        name = "departments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_departments_name",
                        columnNames = "name"
                )
        }
)
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull(message = "Department id is required")
    @Positive(message = "Department id must be positive")
    private Long id;

    @Column(nullable = false, length = 255)
    @NotBlank(message = "Department name must not be blank")
    @Size(max = 20, message = "Department name must not exceed 20 symbols")
    private String name;

    @Column(nullable = false, length = 255)
    @NotBlank(message = "Building must not be blank")
    @Size(max = 20, message = "Department name must not exceed 20 symbols")
    private String building;

    public Department() {
    }
}

