package com.fuib.rutherford.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(
        name = "professors",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_professors_email",
                        columnNames = "email"
                )
        }
)
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(name = "department_id", nullable = false)
    private Long departmentId;

    protected Professor() {
    }
}
