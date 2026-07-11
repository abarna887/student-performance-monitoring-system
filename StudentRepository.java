
package com.student.Spms.repositories;

import com.student.Spms.models.AssignSkills;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacultySkillsRepository extends JpaRepository<AssignSkills, Long> {

    List<AssignSkills> findByDepartmentName(String departmentName);

}