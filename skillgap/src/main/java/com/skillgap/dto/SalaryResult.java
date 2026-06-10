package com.skillgap.dto;

public class SalaryResult {

    private double predictedSalary;
    private String demandLevel;
    private String recommendation;

    public double getPredictedSalary() {
        return predictedSalary;
    }

    public void setPredictedSalary(double predictedSalary) {
        this.predictedSalary = predictedSalary;
    }

    public String getDemandLevel() {
        return demandLevel;
    }

    public void setDemandLevel(String demandLevel) {
        this.demandLevel = demandLevel;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}