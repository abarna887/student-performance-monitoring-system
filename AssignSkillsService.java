package com.student.Spms.repositories;

import com.student.Spms.models.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsRepository extends JpaRepository<Skill, Long> {
    Skill findByUsernameAndPasswordAndRole(String username, String password, String role);
}

