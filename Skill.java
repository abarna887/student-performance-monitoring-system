package com.student.Spms.models;

import jakarta.persistence.*;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "department_summary")
public class DepartmentSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter private String department;
    @Setter private int year; // ✅ Year field mukkiyam
    @Setter private String incharge;
    @Setter private int totalStudents;
    @Setter private double averageScore;
    @Setter private String overallStatus;
    @Setter private String weakAreas;

    public DepartmentSummary(int avgPercentage, List<String> weakAreas) {

    }

    public DepartmentSummary() {

    }

    // Getters
    public Long getId() { return id; }
    public String getDepartment() { return department; }
    public int getYear() { return year; }
    public String getIncharge() { return incharge; }
    public int getTotalStudents() { return totalStudents; }
    public double getAverageScore() { return averageScore; }
    public String getOverallStatus() { return overallStatus; }
    public String getWeakAreas() { return weakAreas; }
}