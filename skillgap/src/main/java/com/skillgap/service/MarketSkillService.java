package com.skillgap.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.MarketSkill;
import com.skillgap.repository.MarketSkillRepository;

@Service
public class MarketSkillService {

    @Autowired
    private MarketSkillRepository repository;

    public List<MarketSkill> getAllSkills() {

        return repository.findAll();

    }
}