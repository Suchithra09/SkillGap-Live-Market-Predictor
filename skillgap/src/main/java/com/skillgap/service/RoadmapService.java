package com.skillgap.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.skillgap.dto.RoadmapResult;

@Service
public class RoadmapService {

    public RoadmapResult generateRoadmap(
            List<String> missingSkills) {

        List<String> roadmap =
                new ArrayList<>();

        int week = 1;

        for(String skill : missingSkills) {

            roadmap.add(
                "Week " + week + "-" + (week + 1)
                + " : Learn " + skill
            );

            week += 2;
        }

        RoadmapResult result =
                new RoadmapResult();

        result.setRoadmapSteps(roadmap);

        result.setCareerGoal(
            "Backend Developer Ready (₹8-12 LPA)"
        );

        return result;
    }
}