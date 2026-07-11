package com.student.Spms.services;

import com.student.Spms.models.Department;
import com.student.Spms.repositories.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public void addDepartment(Department dept){
        departmentRepository.save(dept);
    }

    public Object getDepartments(){
        return departmentRepository.findAll();
    }
}