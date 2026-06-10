package com.skillgap.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.skillgap.dto.ResumeResult;

@Service
public class ResumeAnalyzerService {

    public ResumeResult analyzeResume(String resumeText) {

        List<String> marketSkills =
                List.of(
                        "Java",
                        "Spring Boot",
                        "MySQL",
                        "AWS",
                        "Docker",
                        "Kafka"
                );

        List<String> missingSkills =
                new ArrayList<>();

        int matched = 0;

        for(String skill : marketSkills) {

            if(resumeText.toLowerCase()
                    .contains(skill.toLowerCase())) {

                matched++;

            } else {

                missingSkills.add(skill);

            }
        }

        int score =
                (matched * 100)
                / marketSkills.size();

        ResumeResult result =
                new ResumeResult();

        result.setScore(score);

        result.setMissingSkills(missingSkills);

        if(score >= 80) {

            result.setRecommendation(
                    "Excellent Resume. Market Ready."
            );

        }
        else if(score >= 60) {

            result.setRecommendation(
                    "Good Resume. Add missing skills for better opportunities."
            );

        }
        else {

            result.setRecommendation(
                    "Resume needs improvement. Focus on high-demand technologies."
            );

        }

        return result;
    }
}