package com.skillgap.dto;

import java.util.List;

public class RoadmapResult {

    private List<String> roadmapSteps;

    private String careerGoal;

    public List<String> getRoadmapSteps() {
        return roadmapSteps;
    }

    public void setRoadmapSteps(List<String> roadmapSteps) {
        this.roadmapSteps = roadmapSteps;
    }

    public String getCareerGoal() {
        return careerGoal;
    }

    public void setCareerGoal(String careerGoal) {
        this.careerGoal = careerGoal;
    }
}