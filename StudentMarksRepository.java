package com.student.Spms.repositories;

import com.student.Spms.models.AddStudents;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultySelectStudentRepository extends JpaRepository<AddStudents, Long> {

}