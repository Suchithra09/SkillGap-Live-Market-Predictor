package com.skillgap.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.User;
import com.skillgap.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    public User saveUser(User user) {

        User savedUser = userRepository.save(user);

        emailService.sendWelcomeEmail(
                savedUser.getEmail(),
                savedUser.getFullName());

        return savedUser;
    }

    public User login(String email, String password) {

        return userRepository.findByEmailAndPassword(email, password);
    }
}