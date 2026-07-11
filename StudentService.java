package com.student.Spms.services;

import com.student.Spms.models.AssignSkills;
import com.student.Spms.repositories.AssignSkillsRepository;
import com.student.Spms.repositories.FacultySkillsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultySkillsService {

    @Autowired
    private FacultySkillsRepository repository;

    public List<AssignSkills> getSkills(String dept){
        return repository.findByDepartmentName(dept);
    }

}