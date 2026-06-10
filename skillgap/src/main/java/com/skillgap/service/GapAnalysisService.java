package com.skillgap.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.dto.SkillGapResult;
import com.skillgap.entity.MarketSkill;
import com.skillgap.entity.Skill;

@Service
public class GapAnalysisService {

    @Autowired
    private MarketSkillService marketSkillService;

    public SkillGapResult analyzeSkills(List<Skill> userSkills) {

        List<MarketSkill> marketSkills =
                marketSkillService.getAllSkills();

        List<String> missingSkills =
                new ArrayList<>();

        int matched = 0;

        for (MarketSkill marketSkill : marketSkills) {

            boolean found = false;

            for (Skill userSkill : userSkills) {

                if (marketSkill.getSkillName() != null &&
                    userSkill.getSkillName() != null &&
                    marketSkill.getSkillName()
                        .equalsIgnoreCase(userSkill.getSkillName())) {

                    found = true;
                    matched++;
                    break;
                }
            }

            if (!found) {

                missingSkills.add(
                        marketSkill.getSkillName());

            }
        }

        int score = 0;

        if (!marketSkills.isEmpty()) {

            score = (matched * 100)
                    / marketSkills.size();

        }

        SkillGapResult result =
                new SkillGapResult();

        result.setMatchScore(score);
        result.setMissingSkills(missingSkills);

        return result;
    }
}