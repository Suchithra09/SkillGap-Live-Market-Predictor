package com.skillgap.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CareerChatController {

    @GetMapping("/career-chat")
    public String chatPage() {

        return "career-chat";
    }

    @PostMapping("/career-chat")
    public String askQuestion(
            @RequestParam String question,
            Model model) {

        String answer =
                getCareerAdvice(question);

        model.addAttribute(
                "answer",
                answer);

        return "career-chat";
    }

    private String getCareerAdvice(
            String question) {

        question =
                question.toLowerCase();

        if(question.contains("java")) {

            return "Learn Spring Boot, REST APIs, MySQL, Docker and AWS.";

        }

        if(question.contains("salary")) {

            return "Focus on Java, Spring Boot, Microservices and Cloud skills to increase salary potential.";

        }

        if(question.contains("react")) {

            return "Learn React, Redux, TypeScript and Next.js.";

        }

        return "Continue learning trending technologies and improve problem-solving skills.";
    }
}