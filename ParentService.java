
package com.student.Spms.services;

import com.student.Spms.models.AddStudents;
import com.student.Spms.models.AssignFaculty;
import com.student.Spms.models.DepartmentSummary;
import com.student.Spms.models.StudentMarks;
import com.student.Spms.repositories.AssignFacultyRepository;
import com.student.Spms.repositories.StudentMarksRepository;
import com.student.Spms.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentSummaryService {

    @Autowired
    private StudentMarksRepository marksRepo;

    @Autowired
    private AssignFacultyRepository facultyRepo;

    public DepartmentSummary getSummary(String dept, int year) {
        // ERROR FIX 1: 'departmentName' illama unga DB field 'department' use pannunga
        // Case mismatch varaama irukka IgnoreCase logic repository-la irukanum
        List<StudentMarks> allMarks = marksRepo.findByDepartmentIgnoreCaseAndYear(dept, year);

        // Debugging: Inga console-la check pannunga data varudha-nu
        System.out.println("Dept: " + dept + ", Year: " + year + ", Marks Found: " + (allMarks != null ? allMarks.size() : 0));

        // Marks illanaalum Summary page load aaganum-na intha logic update pannunga
        String dbIncharge = facultyRepo.findInchargeByDepartmentAndYear(dept,year);
        String finalIncharge = (dbIncharge != null) ? dbIncharge : "Not Assigned";

        if (allMarks == null || allMarks.isEmpty()) {
            // Marks illana null anuppama, basic info mattum anuppalaam
            DepartmentSummary emptySummary = new DepartmentSummary();
            emptySummary.setDepartment(dept);
            emptySummary.setIncharge(finalIncharge);
            emptySummary.setTotalStudents(0);
            emptySummary.setAverageScore(0);
            emptySummary.setWeakAreas("No Data");
            emptySummary.setOverallStatus("No Records");
            return emptySummary;
        }

        // Calculation logic
        double total = allMarks.stream().mapToInt(StudentMarks::getMark).sum();
        int maxPossible = allMarks.size() * 20;
        int avgPercentage = (int) ((total / maxPossible) * 100);

        String weakAreas = allMarks.stream()
                .filter(m -> m.getMark() < 10)
                .map(StudentMarks::getSkillName)
                .distinct()
                .limit(2)
                .collect(Collectors.joining(", "));

        DepartmentSummary summary = new DepartmentSummary();
        summary.setDepartment(dept);
        summary.setIncharge(finalIncharge);
        summary.setTotalStudents((int) allMarks.stream().map(StudentMarks::getStudentName).distinct().count());
        summary.setAverageScore(avgPercentage);
        summary.setWeakAreas(weakAreas.isEmpty() ? "None" : weakAreas);
        summary.setOverallStatus(avgPercentage >= 50 ? "Stable" : "Needs Attention");

        return summary;
    }
}