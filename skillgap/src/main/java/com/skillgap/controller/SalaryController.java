package com.skillgap.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.skillgap.dto.SalaryResult;
import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.service.SalaryService;
import com.skillgap.service.SkillService;

@Controller
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    @Autowired
    private SkillService skillService;

    @GetMapping("/salary-predictor")
    public String predictSalary(
            HttpSession session,
            Model model) {

        User user =
            (User) session.getAttribute("loggedUser");

        List<Skill> skills =
                skillService.getSkillsByUser(user);

        // Experience from registration
        int experience = 0;

        SalaryResult result =
                salaryService.predictSalary(
                        experience,
                        skills);

        model.addAttribute("salaryResult", result);

        return "salary-predictor";
    }
}