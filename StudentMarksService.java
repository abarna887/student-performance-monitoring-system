package com.student.Spms.services;

import com.student.Spms.models.AssignFaculty;
import com.student.Spms.repositories.AssignFacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultyService {

    @Autowired
    private AssignFacultyRepository assignFacultyRepository;

    public List<AssignFaculty> getFacultyByDepartment(String dept, int year) {
        // 'findByDepartmentAndYear' nu call pannunga
        return assignFacultyRepository.findByDepartmentIgnoreCaseAndYear(dept, year);
    }


    // Recommendation logic...

    // Recommendations logic ingaye irukattum...


    public String getRecommendation(String skillName, int mark) {
        if (skillName == null) return "Focus on basics."; // Null check safe-ku

        if (mark < 10) {
            switch (skillName.toLowerCase()) {
                case "java": return "Recommended: Java Full Course (YouTube - Telusko)";
                case "python": return "Recommended: Python for Beginners (Coursera Free)";
                case "communication": return "Recommended: Business Communication (NPTEL)";
                case "sql": return "Recommended: SQL Practice (HackerRank)";
                default: return "Focus more on " + skillName + " basics.";
            }
        }
        return "Great job! Keep it up.";
    }
}