package com.skillgap.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.Admin;
import com.skillgap.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repository;

    public boolean login(
            String username,
            String password) {

        Admin admin =
                repository.findByUsername(username);

        return admin != null &&
               admin.getPassword()
                    .equals(password);
    }
}