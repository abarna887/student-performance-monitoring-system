//
//package com.student.Spms.services;
//
//import com.student.Spms.models.AssignFaculty;
//import com.student.Spms.repositories.AssignFacultyRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class AssignFacultyService {
//
//    @Autowired
//    private AssignFacultyRepository assignFacultyRepository;
//
//    public AssignFaculty assignFaculty(AssignFaculty faculty){
//
//        return assignFacultyRepository.save(faculty);
//    }
//}

package com.student.Spms.services;

import com.student.Spms.models.AssignFaculty;
import com.student.Spms.repositories.AssignFacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssignFacultyService {
    @Autowired
    private AssignFacultyRepository facultyRepo;

    public String saveFaculty(AssignFaculty faculty) {
        facultyRepo.save(faculty);
        return "Faculty assigned successfully";
    }
}