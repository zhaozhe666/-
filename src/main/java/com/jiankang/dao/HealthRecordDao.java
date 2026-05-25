package com.jiankang.dao;

import com.jiankang.model.HealthRecord;
import com.jiankang.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HealthRecordDao {
    public void insert(HealthRecord record) throws SQLException {
        String sql = "INSERT INTO health_records(user_id, weight, height, systolic_pressure, diastolic_pressure, heart_rate, temperature, sleep_hours, exercise_minutes, mood, remark, record_date) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection connection = DBUtil.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            fillInsertStatement(statement, record);
            statement.executeUpdate();
        }
    }

    public void update(HealthRecord record) throws SQLException {
        String sql = "UPDATE health_records SET weight = ?, height = ?, systolic_pressure = ?, diastolic_pressure = ?, heart_rate = ?, temperature = ?, sleep_hours = ?, exercise_minutes = ?, mood = ?, remark = ?, record_date = ? WHERE id = ? AND user_id = ?";
        try (Connection connection = DBUtil.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, record.getWeight());
            setNullableDouble(statement, 2, record.getHeight());
            statement.setInt(3, record.getSystolicPressure());
            statement.setInt(4, record.getDiastolicPressure());
            statement.setInt(5, record.getHeartRate());
            statement.setDouble(6, record.getTemperature());
            setNullableDouble(statement, 7, record.getSleepHours());
            setNullableInt(statement, 8, record.getExerciseMinutes());
            statement.setString(9, record.getMood());
            statement.setString(10, record.getRemark());
            statement.setDate(11, record.getRecordDate());
            statement.setInt(12, record.getId());
            statement.setInt(13, record.getUserId());
            statement.executeUpdate();
        }
    }

    public void delete(Integer id, Integer userId) throws SQLException {
        String sql = "DELETE FROM health_records WHERE id = ? AND user_id = ?";
        try (Connection connection = DBUtil.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, userId);
            statement.executeUpdate();
        }
    }

    public HealthRecord findById(Integer id, Integer userId) throws SQLException {
        String sql = "SELECT * FROM health_records WHERE id = ? AND user_id = ?";
        try (Connection connection = DBUtil.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, userId);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? mapRecord(rs) : null;
            }
        }
    }

    public List<HealthRecord> findByUser(Integer userId, Date startDate, Date endDate) throws SQLException {
        List<HealthRecord> records = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM health_records WHERE user_id = ?");
        if (startDate != null) {
            sql.append(" AND record_date >= ?");
        }
        if (endDate != null) {
            sql.append(" AND record_date <= ?");
        }
        sql.append(" ORDER BY record_date DESC, id DESC");
        try (Connection connection = DBUtil.getConnection(); PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            int index = 1;
            statement.setInt(index++, userId);
            if (startDate != null) {
                statement.setDate(index++, startDate);
            }
            if (endDate != null) {
                statement.setDate(index, endDate);
            }
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    records.add(mapRecord(rs));
                }
            }
        }
        return records;
    }

    private void fillInsertStatement(PreparedStatement statement, HealthRecord record) throws SQLException {
        statement.setInt(1, record.getUserId());
        statement.setDouble(2, record.getWeight());
        setNullableDouble(statement, 3, record.getHeight());
        statement.setInt(4, record.getSystolicPressure());
        statement.setInt(5, record.getDiastolicPressure());
        statement.setInt(6, record.getHeartRate());
        statement.setDouble(7, record.getTemperature());
        setNullableDouble(statement, 8, record.getSleepHours());
        setNullableInt(statement, 9, record.getExerciseMinutes());
        statement.setString(10, record.getMood());
        statement.setString(11, record.getRemark());
        statement.setDate(12, record.getRecordDate());
    }

    private void setNullableDouble(PreparedStatement statement, int index, Double value) throws SQLException {
        if (value == null) {
            statement.setNull(index, java.sql.Types.DOUBLE);
        } else {
            statement.setDouble(index, value);
        }
    }

    private void setNullableInt(PreparedStatement statement, int index, Integer value) throws SQLException {
        if (value == null) {
            statement.setNull(index, java.sql.Types.INTEGER);
        } else {
            statement.setInt(index, value);
        }
    }

    private HealthRecord mapRecord(ResultSet rs) throws SQLException {
        HealthRecord record = new HealthRecord();
        record.setId(rs.getInt("id"));
        record.setUserId(rs.getInt("user_id"));
        record.setWeight(rs.getDouble("weight"));
        double height = rs.getDouble("height");
        record.setHeight(rs.wasNull() ? null : height);
        record.setSystolicPressure(rs.getInt("systolic_pressure"));
        record.setDiastolicPressure(rs.getInt("diastolic_pressure"));
        record.setHeartRate(rs.getInt("heart_rate"));
        record.setTemperature(rs.getDouble("temperature"));
        double sleepHours = rs.getDouble("sleep_hours");
        record.setSleepHours(rs.wasNull() ? null : sleepHours);
        int exerciseMinutes = rs.getInt("exercise_minutes");
        record.setExerciseMinutes(rs.wasNull() ? null : exerciseMinutes);
        record.setMood(rs.getString("mood"));
        record.setRemark(rs.getString("remark"));
        record.setRecordDate(rs.getDate("record_date"));
        record.setCreatedAt(rs.getTimestamp("created_at"));
        return record;
    }
}