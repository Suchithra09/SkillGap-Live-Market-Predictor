package com.skillgap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillgap.entity.Admin;

public interface AdminRepository
        extends JpaRepository<Admin, Long>{

    Admin findByUsername(String username);
}