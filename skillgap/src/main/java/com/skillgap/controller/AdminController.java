package com.skillgap.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.skillgap.repository.JobRepository;
import com.skillgap.repository.MarketSkillRepository;
import com.skillgap.repository.UserRepository;
import com.skillgap.service.AdminService;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private MarketSkillRepository marketSkillRepository;

    @GetMapping("/admin-login")
    public String loginPage() {

        return "admin-login";
    }

    @PostMapping("/admin-login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session) {

        if(adminService.login(username,password)) {

            session.setAttribute(
                    "admin",
                    username);

            return "redirect:/admin-dashboard";
        }

        return "admin-login";
    }

    @GetMapping("/admin-dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalUsers",
                userRepository.count());

        model.addAttribute("totalJobs",
                jobRepository.count());

        model.addAttribute("totalSkills",
                marketSkillRepository.count());

        return "admin-dashboard";
       
    }
    @GetMapping("/admin/users")
    public String manageUsers(Model model) {

        model.addAttribute(
                "users",
                userRepository.findAll());

        return "admin-users";
    }
}