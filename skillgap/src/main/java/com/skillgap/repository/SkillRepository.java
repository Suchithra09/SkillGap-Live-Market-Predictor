package com.skillgap.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillgap.entity.Skill;
import com.skillgap.entity.User;

public interface SkillRepository
        extends JpaRepository<Skill, Long> {

    List<Skill> findByUser(User user);

}