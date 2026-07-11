package com.student.Spms.repositories;

import com.student.Spms.models.Department;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    }
