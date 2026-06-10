package com.skillgap.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.repository.SkillRepository;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    public Skill saveSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }
    public List<Skill> getSkillsByUser(User user){

        return skillRepository.findByUser(user);

    }

	public @Nullable Object getSkillsByUser1(User user) {
		// TODO Auto-generated method stub
		return null;
	}
}