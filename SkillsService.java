package com.student.Spms.services;

import com.student.Spms.models.AddStudents;
import com.student.Spms.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FacultySelectStudentService {

    @Autowired
    private StudentRepository studentRepository;

    public AddStudents getStudentDetails(Long id){

        return studentRepository.findById(id).orElse(null);

    }
}