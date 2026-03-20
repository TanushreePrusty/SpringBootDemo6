package org.example.basicsetup6.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "student_details")  // Custom table name
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")  // Custom column name
    private Long id;

    @Column(name = "student_name", nullable = false, length = 100)
    private String name;

    @Column(name = "student_email", unique = true, nullable = false)
    private String email;

    @Column(name = "student_course", length = 50)
    private String course;
}
