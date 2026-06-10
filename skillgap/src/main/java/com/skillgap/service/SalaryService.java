package com.skillgap.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skillgap.dto.SalaryResult;
import com.skillgap.entity.Skill;

@Service
public class SalaryService {

    public SalaryResult predictSalary(
            int experience,
            List<Skill> skills) {

        double salary = 4.0; // Base Salary

        for (Skill skill : skills) {

            String skillName =
                    skill.getSkillName().toLowerCase();

            switch (skillName) {

                case "java":
                    salary += 0.5;
                    break;

                case "spring boot":
                    salary += 1.0;
                    break;

                case "mysql":
                    salary += 0.5;
                    break;

                case "aws":
                    salary += 1.5;
                    break;

                case "docker":
                    salary += 1.0;
                    break;

                case "kafka":
                    salary += 1.0;
                    break;

                case "microservices":
                    salary += 1.0;
                    break;
            }
        }

        // Experience Bonus

        salary += experience * 0.75;

        SalaryResult result =
                new SalaryResult();

        result.setPredictedSalary(salary);

        if (salary >= 10) {

            result.setDemandLevel("Very High");

            result.setRecommendation(
                "You are ready for high-paying product company roles."
            );

        } else if (salary >= 7) {

            result.setDemandLevel("High");

            result.setRecommendation(
                "Learn Kafka and Microservices to reach 10+ LPA."
            );

        } else {

            result.setDemandLevel("Moderate");

            result.setRecommendation(
                "Add AWS, Docker and Spring Boot skills."
            );
        }

        return result;
    }
}