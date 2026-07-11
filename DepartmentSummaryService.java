
package com.student.Spms.repositories;

import com.student.Spms.models.AddStudents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StudentRepository extends JpaRepository<AddStudents, Long> {

    @Query("SELECT s.department, COUNT(s.id) FROM AddStudents s GROUP BY s.department")
    List<Object[]> getDepartmentStudentCount();

    List<AddStudents> findByDepartmentAndYear(String dept, int year);

    AddStudents findByUsername(String username);

    AddStudents findByRollNo(String rollNo);

}
