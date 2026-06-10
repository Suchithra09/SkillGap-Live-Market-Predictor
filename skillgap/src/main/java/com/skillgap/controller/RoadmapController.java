package com.skillgap.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.skillgap.dto.RoadmapResult;
import com.skillgap.dto.SkillGapResult;
import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.service.GapAnalysisService;
import com.skillgap.service.RoadmapService;
import com.skillgap.service.SkillService;

@Controller
public class RoadmapController {

    @Autowired
    private SkillService skillService;

    @Autowired
    private GapAnalysisService gapAnalysisService;

    @Autowired
    private RoadmapService roadmapService;

    @GetMapping("/roadmap")
    public String roadmap(
            HttpSession session,
            Model model) {

        User user =
            (User) session.getAttribute("loggedUser");

        List<Skill> skills =
                skillService.getSkillsByUser(user);

        SkillGapResult gapResult =
                gapAnalysisService
                        .analyzeSkills(skills);

        RoadmapResult roadmapResult =
                roadmapService.generateRoadmap(
                        gapResult.getMissingSkills());

        model.addAttribute(
                "roadmapResult",
                roadmapResult);

        return "roadmap";
    }
}