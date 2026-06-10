package com.skillgap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.skillgap.entity.Skill;
import com.skillgap.entity.User;
import com.skillgap.service.SkillService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SkillController {

    @Autowired
    private SkillService skillService;

    @GetMapping("/skills")
    public String skillsPage(Model model) {

        model.addAttribute("skill", new Skill());

        return "skills";
    }

    @PostMapping("/skills")
    public String addSkill(@ModelAttribute Skill skill,
                           HttpSession session) {

        User user =
          (User) session.getAttribute("loggedUser");

        skill.setUser(user);

        skillService.saveSkill(skill);

        return "redirect:/view-skills";
    }
    @GetMapping("/view-skills")
    public String viewSkills(Model model,
                             HttpSession session) {

        User user =
          (User) session.getAttribute("loggedUser");

        model.addAttribute(
            "skills",
            skillService.getSkillsByUser(user)
        );

        return "view-skills";
    }
    

    @GetMapping("/delete-skill/{id}")
    public String deleteSkill(@PathVariable Long id) {

        skillService.deleteSkill(id);

        return "redirect:/view-skills";
    }
}