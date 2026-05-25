package com.jiankang.service;

import com.jiankang.model.HealthRecord;

public class HealthCheckService {
    public String evaluate(HealthRecord record) {
        StringBuilder builder = new StringBuilder();
        if (record.getWeight() == null || record.getWeight() < 30 || record.getWeight() > 200) {
            builder.append("体重建议填写 30-200kg；");
        }
        if (record.getSystolicPressure() == null || record.getSystolicPressure() < 90 || record.getSystolicPressure() > 140) {
            builder.append("收缩压通常建议 90-140mmHg；");
        }
        if (record.getDiastolicPressure() == null || record.getDiastolicPressure() < 60 || record.getDiastolicPressure() > 90) {
            builder.append("舒张压通常建议 60-90mmHg；");
        }
        if (record.getHeartRate() == null || record.getHeartRate() < 60 || record.getHeartRate() > 100) {
            builder.append("心率通常建议 60-100次/分；");
        }
        if (record.getTemperature() == null || record.getTemperature() < 36.0 || record.getTemperature() > 37.3) {
            builder.append("体温通常建议 36.0-37.3℃；");
        }
        return builder.length() == 0 ? "数据在常见合理范围内" : builder.toString();
    }
}