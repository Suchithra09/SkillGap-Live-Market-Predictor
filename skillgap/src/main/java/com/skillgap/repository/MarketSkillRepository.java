package com.skillgap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillgap.entity.MarketSkill;

public interface MarketSkillRepository
        extends JpaRepository<MarketSkill, Long> {

}