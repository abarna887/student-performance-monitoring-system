package com.student.Spms.models;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "students_attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String rollNo;
    private String department;
    private int year;
    private int totalClasses; // Total working days
    private int attendedClasses; // Present days
    private double percentage; // (Attended / Total) * 100
}