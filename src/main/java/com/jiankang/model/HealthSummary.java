package com.jiankang.model;

public class HealthSummary {
    private int totalCount;
    private int excellentCount;
    private int warningCount;
    private int highRiskCount;
    private double averageWeight;
    private double averageBmi;
    private int averageScore;
    private HealthRecord latestRecord;

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getExcellentCount() {
        return excellentCount;
    }

    public void setExcellentCount(int excellentCount) {
        this.excellentCount = excellentCount;
    }

    public int getWarningCount() {
        return warningCount;
    }

    public void setWarningCount(int warningCount) {
        this.warningCount = warningCount;
    }

    public int getHighRiskCount() {
        return highRiskCount;
    }

    public void setHighRiskCount(int highRiskCount) {
        this.highRiskCount = highRiskCount;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }

    public double getAverageBmi() {
        return averageBmi;
    }

    public void setAverageBmi(double averageBmi) {
        this.averageBmi = averageBmi;
    }

    public int getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(int averageScore) {
        this.averageScore = averageScore;
    }

    public HealthRecord getLatestRecord() {
        return latestRecord;
    }

    public void setLatestRecord(HealthRecord latestRecord) {
        this.latestRecord = latestRecord;
    }

    public int getStableCount() {
        return totalCount - warningCount - highRiskCount;
    }

    public int getAverageScoreWidth() {
        return Math.max(averageScore, 8);
    }
}