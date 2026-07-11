
package com.student.Spms.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Setter;
@Data
@Entity
@Table(name = "assign_faculty")
public class AssignFaculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String facultyName;
    private String department;
    private int year; // ✅ Intha line irukka-nu paarunga

    // Getters and Setters
    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}
