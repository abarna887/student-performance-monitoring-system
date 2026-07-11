package com.student.Spms.repositories;

import com.student.Spms.models.StudentMarks; // Model name correct-ah check pannunga
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentMarksRepository extends JpaRepository<StudentMarks, Long> {

    // 1. Student name search
    List<StudentMarks> findByStudentName(String studentName);

    // 2. Department and Year filter
    // 'departmentName' illama verum 'department' use pannunga
    List<StudentMarks> findByDepartmentAndYear(String department, int year);

    // 3. Case insensitive department search (Small/Caps mismatch-ah fix pannum)
    // 'department' nu maathunga
    List<StudentMarks> findByDepartmentIgnoreCase(String department);

    // 4. Combined filter with IgnoreCase (Safe option for Summary)
    List<StudentMarks> findByDepartmentIgnoreCaseAndYear(String department, int year);

    List<StudentMarks> findByRollNo(String rollNo);

    List<StudentMarks> getMarksByRollNo(String rollNo);
}