package com.student.Spms.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "faculty_assignment")
public class FacultyAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String facultyName;
    private String department;
    private int year;
}