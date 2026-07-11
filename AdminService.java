package com.student.Spms.repositories;

import com.student.Spms.models.AddStudents;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacultyStudentRepository extends JpaRepository<AddStudents, Long> {

    List<AddStudents> findByDepartment(String department);

}
