package com.skillgap.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.Job;
import com.skillgap.entity.Skill;
import com.skillgap.repository.JobRepository;

@Service
public class JobRecommendationService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> recommendJobs(
            List<Skill> userSkills) {

        List<Job> allJobs =
                jobRepository.findAll();

        List<Job> recommendedJobs =
                new ArrayList<>();

        for(Job job : allJobs) {

            String requiredSkills =
                    job.getRequiredSkills()
                    .toLowerCase();

            int matchCount = 0;

            for(Skill skill : userSkills) {

                if(skill.getSkillName() != null &&
                   requiredSkills.contains(
                   skill.getSkillName().toLowerCase())) {

                    matchCount++;
                }
            }

            if(matchCount > 0) {

                recommendedJobs.add(job);

            }
        }

        return recommendedJobs;
    }
}