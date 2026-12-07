package com.fuib.rutherford.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@NoArgsConstructor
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

    public Professor(Long id, String name, String email, Department department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    public Professor(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email; this.department = department;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false, length = 255)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "department_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_professors_departments")
    )
    private Department department;

}
