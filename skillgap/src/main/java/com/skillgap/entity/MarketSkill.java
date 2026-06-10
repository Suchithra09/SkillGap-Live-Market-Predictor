package com.skillgap.entity;

import jakarta.persistence.*;

@Entity
@Table(name="market_skill")
public class MarketSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skillName;

    private Integer demandPercentage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public Integer getDemandPercentage() {
        return demandPercentage;
    }

    public void setDemandPercentage(Integer demandPercentage) {
        this.demandPercentage = demandPercentage;
    }
}