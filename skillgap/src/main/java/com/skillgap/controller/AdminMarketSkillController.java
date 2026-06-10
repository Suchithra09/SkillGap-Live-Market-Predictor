package com.skillgap.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.skillgap.entity.MarketSkill;
import com.skillgap.repository.MarketSkillRepository;

@Controller
@RequestMapping("/admin")
public class AdminMarketSkillController {

    @Autowired
    private MarketSkillRepository repository;

    @GetMapping("/skills")
    public String viewSkills(Model model) {

        List<MarketSkill> skills =
                repository.findAll();

        model.addAttribute("skills", skills);

        return "admin-skills";
    }

    @GetMapping("/add-skill")
    public String addSkillPage(Model model) {

        model.addAttribute(
                "marketSkill",
                new MarketSkill());

        return "add-skill";
    }

    @PostMapping("/save-skill")
    public String saveSkill(
            @ModelAttribute MarketSkill skill) {

        repository.save(skill);

        return "redirect:/admin/skills";
    }

    @GetMapping("/delete-skill/{id}")
    public String deleteSkill(
            @PathVariable Long id) {

        repository.deleteById(id);

        return "redirect:/admin/skills";
    }
}