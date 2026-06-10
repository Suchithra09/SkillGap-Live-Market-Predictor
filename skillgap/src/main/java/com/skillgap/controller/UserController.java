package com.skillgap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.skillgap.entity.User;
import com.skillgap.repository.UserRepository;
import com.skillgap.service.EmailService;
import com.skillgap.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    

        @Autowired
        private UserRepository userRepository;

        @Autowired
        private EmailService emailService;

   
    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute User user) {

        userRepository.save(user);

        emailService.sendWelcomeEmail(
                user.getEmail(),
                user.getFullName());

        return "registration-success";
    }
    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model,
                            HttpSession session) {

        User user = userService.login(email, password);

        if(user != null) {

            session.setAttribute("loggedUser", user);

            model.addAttribute("user", user);

            return "dashboard";
        }

        model.addAttribute("error",
                "Invalid Email or Password");

        return "login";
    }
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session,
                            Model model) {

        User user =
          (User) session.getAttribute("loggedUser");

        if(user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "dashboard";
    }
    @GetMapping("/analytics")
    public String analyticsPage() {

        return "analytics";
    }
    
}