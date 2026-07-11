package com.student.Spms.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Setter;
@Setter
@Entity
@Data
@Table(name = "student_marks")
public class StudentMarks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private int year;
    private String skillName;
    private int mark;
    private String recommendation;
    private String department;
    private String rollNo;
    private boolean alertStatus;
}
