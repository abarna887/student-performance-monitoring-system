package com.student.Spms.services;

import com.student.Spms.models.Department;
import com.student.Spms.repositories.FacultyDepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FacultyDepartmentService {

    @Autowired
    private FacultyDepartmentRepository departmentRepository;

    public List<Department> getDepartments(){

        return departmentRepository.findAll();

    }
}