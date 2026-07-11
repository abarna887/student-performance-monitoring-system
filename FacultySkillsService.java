
package com.student.Spms.services;

import com.student.Spms.models.AssignSkills;
import com.student.Spms.repositories.AssignSkillsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignSkillsService {

    @Autowired
    private AssignSkillsRepository repo;

    // ADD SKILL
    public AssignSkills assignSkill(AssignSkills skill){

        return repo.save(skill);
    }

    // VIEW ALL SKILLS
    public List<AssignSkills> getAllSkills(){

        return repo.findAll();
    }

    // UPDATE SKILL
    public AssignSkills updateSkill(Long id, AssignSkills skill){

        AssignSkills s = repo.findById(id).orElse(null);

        if(s!=null){

            s.setDepartmentName(skill.getDepartmentName());
            s.setSkillName(skill.getSkillName());
            s.setWeightage(skill.getWeightage());

            return repo.save(s);
        }

        return null;
    }

    // DELETE SKILL
    public void deleteSkill(Long id){

        repo.deleteById(id);
    }

}