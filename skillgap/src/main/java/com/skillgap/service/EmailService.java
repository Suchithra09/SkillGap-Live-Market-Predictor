package com.skillgap.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendWelcomeEmail(
            String to,
            String name) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Welcome to SkillGap");

        message.setText(

                "Hello " + name +

                "\n\nWelcome to SkillGap Live Market Predictor."

                + "\n\nAnalyze Skills"
                + "\nPredict Salary"
                + "\nGet Job Recommendations"

                + "\n\nThank You");

        mailSender.send(message);
    }
}