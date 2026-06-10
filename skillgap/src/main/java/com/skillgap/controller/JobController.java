package com.skillgap.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.skillgap.entity.Job;
import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.service.JobRecommendationService;
import com.skillgap.service.SkillService;

@Controller
public class JobController {

    @Autowired
    private SkillService skillService;

    @Autowired
    private JobRecommendationService
            recommendationService;

    @GetMapping("/jobs")
    public String jobs(
            HttpSession session,
            Model model) {

        User user =
            (User) session.getAttribute("loggedUser");

        List<Skill> skills =
                skillService.getSkillsByUser(user);

        List<Job> jobs =
                recommendationService
                .recommendJobs(skills);

        model.addAttribute("jobs", jobs);

        return "jobs";
    }
}