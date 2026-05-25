package com.jiankang.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class HealthRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer userId;
    private Double weight;
    private Double height;
    private Integer systolicPressure;
    private Integer diastolicPressure;
    private Integer heartRate;
    private Double temperature;
    private Double sleepHours;
    private Integer exerciseMinutes;
    private String mood;
    private String remark;
    private Date recordDate;
    private Timestamp createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Integer getSystolicPressure() {
        return systolicPressure;
    }

    public void setSystolicPressure(Integer systolicPressure) {
        this.systolicPressure = systolicPressure;
    }

    public Integer getDiastolicPressure() {
        return diastolicPressure;
    }

    public void setDiastolicPressure(Integer diastolicPressure) {
        this.diastolicPressure = diastolicPressure;
    }

    public Integer getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(Integer heartRate) {
        this.heartRate = heartRate;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(Double sleepHours) {
        this.sleepHours = sleepHours;
    }

    public Integer getExerciseMinutes() {
        return exerciseMinutes;
    }

    public void setExerciseMinutes(Integer exerciseMinutes) {
        this.exerciseMinutes = exerciseMinutes;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Double getBmi() {
        if (height == null || height <= 0 || weight == null || weight <= 0) {
            return null;
        }
        double meter = height / 100.0;
        return Math.round(weight / (meter * meter) * 10.0) / 10.0;
    }

    public String getBmiLevel() {
        Double bmi = getBmi();
        if (bmi == null) {
            return "未填写";
        }
        if (bmi < 18.5) {
            return "偏瘦";
        }
        if (bmi < 24) {
            return "标准";
        }
        if (bmi < 28) {
            return "超重";
        }
        return "肥胖";
    }

    public String getPressureLevel() {
        if (systolicPressure == null || diastolicPressure == null) {
            return "未填写";
        }
        if (systolicPressure >= 160 || diastolicPressure >= 100) {
            return "高危";
        }
        if (systolicPressure > 140 || diastolicPressure > 90) {
            return "偏高";
        }
        if (systolicPressure < 90 || diastolicPressure < 60) {
            return "偏低";
        }
        return "正常";
    }

    public String getTemperatureLevel() {
        if (temperature == null) {
            return "未填写";
        }
        if (temperature >= 38.0) {
            return "发热";
        }
        if (temperature > 37.3 || temperature < 36.0) {
            return "异常";
        }
        return "正常";
    }

    public String getHeartRateLevel() {
        if (heartRate == null) {
            return "未填写";
        }
        if (heartRate < 60) {
            return "偏低";
        }
        if (heartRate > 100) {
            return "偏高";
        }
        return "正常";
    }

    public int getHealthScore() {
        int score = 100;
        Double bmi = getBmi();
        if (bmi != null && (bmi < 18.5 || bmi >= 28)) {
            score -= 15;
        } else if (bmi != null && bmi >= 24) {
            score -= 8;
        }
        if (!"正常".equals(getPressureLevel())) {
            score -= "高危".equals(getPressureLevel()) ? 25 : 12;
        }
        if (!"正常".equals(getHeartRateLevel())) {
            score -= 10;
        }
        if (!"正常".equals(getTemperatureLevel())) {
            score -= "发热".equals(getTemperatureLevel()) ? 18 : 8;
        }
        if (sleepHours != null && (sleepHours < 6 || sleepHours > 10)) {
            score -= 8;
        }
        if (exerciseMinutes != null && exerciseMinutes < 20) {
            score -= 6;
        }
        return Math.max(score, 0);
    }

    public String getRiskLevel() {
        int score = getHealthScore();
        if (score >= 85) {
            return "优秀";
        }
        if (score >= 70) {
            return "关注";
        }
        if (score >= 55) {
            return "预警";
        }
        return "高危";
    }

    public String getRiskClass() {
        String risk = getRiskLevel();
        if ("优秀".equals(risk)) {
            return "success";
        }
        if ("关注".equals(risk)) {
            return "info";
        }
        if ("预警".equals(risk)) {
            return "warning";
        }
        return "danger";
    }
}