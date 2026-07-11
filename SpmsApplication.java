package com.student.Spms.services;

import com.student.Spms.models.AddStudents;
import com.student.Spms.repositories.FacultyStudentRepository;
import com.student.Spms.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyStudentService {

    @Autowired
    private FacultyStudentRepository studentRepository;

    public List<AddStudents> getStudentsByCourse(String course){

        return studentRepository.findByDepartment(course);

    }
}
