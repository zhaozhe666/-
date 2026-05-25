package com.jiankang.service;

import com.jiankang.model.HealthRecord;
import com.jiankang.model.HealthSummary;

import java.util.List;

public class HealthAnalyticsService {
    public HealthSummary summarize(List<HealthRecord> records) {
        HealthSummary summary = new HealthSummary();
        if (records == null || records.isEmpty()) {
            return summary;
        }
        summary.setTotalCount(records.size());
        summary.setLatestRecord(records.get(0));

        double weightTotal = 0;
        double bmiTotal = 0;
        int bmiCount = 0;
        int scoreTotal = 0;
        int excellent = 0;
        int warning = 0;
        int highRisk = 0;

        for (HealthRecord record : records) {
            if (record.getWeight() != null) {
                weightTotal += record.getWeight();
            }
            if (record.getBmi() != null) {
                bmiTotal += record.getBmi();
                bmiCount++;
            }
            scoreTotal += record.getHealthScore();
            if ("优秀".equals(record.getRiskLevel())) {
                excellent++;
            } else if ("预警".equals(record.getRiskLevel())) {
                warning++;
            } else if ("高危".equals(record.getRiskLevel())) {
                highRisk++;
            }
        }

        summary.setAverageWeight(round(weightTotal / records.size()));
        summary.setAverageBmi(bmiCount == 0 ? 0 : round(bmiTotal / bmiCount));
        summary.setAverageScore(Math.round((float) scoreTotal / records.size()));
        summary.setExcellentCount(excellent);
        summary.setWarningCount(warning);
        summary.setHighRiskCount(highRisk);
        return summary;
    }

    private double round(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}