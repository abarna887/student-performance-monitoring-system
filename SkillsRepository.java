package com.student.Spms.repositories;

import com.student.Spms.models.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyDepartmentRepository extends JpaRepository<Department, Long> {

}
