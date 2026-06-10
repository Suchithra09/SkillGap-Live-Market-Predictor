package com.skillgap.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.skillgap.dto.SkillGapResult;
import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.service.GapAnalysisService;
import com.skillgap.service.SkillService;

@Controller
public class GapAnalysisController {

    @Autowired
    private GapAnalysisService gapAnalysisService;

    @Autowired
    private SkillService skillService;

    @GetMapping("/skill-gap")
    public String analyzeGap(
            HttpSession session,
            Model model) {

        User user =
           (User) session.getAttribute("loggedUser");

        List<Skill> userSkills =
                skillService.getSkillsByUser(user);

        SkillGapResult result =
                gapAnalysisService
                .analyzeSkills(userSkills);

        model.addAttribute("result", result);

        return "skill-gap";
    }
}