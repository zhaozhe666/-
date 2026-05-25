package com.jiankang.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DBUtil {
    private static final String DRIVER = "com.mysql.jdbc.Driver";
    private static final String ROOT_URL = "jdbc:mysql://localhost:3306/?useUnicode=true&characterEncoding=utf8&useSSL=false";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/health_manager?useUnicode=true&characterEncoding=utf8&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "414290";

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    private DBUtil() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection rootConnection = DriverManager.getConnection(ROOT_URL, USER, PASSWORD);
             Statement statement = rootConnection.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS health_manager DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci");
        } catch (SQLException ex) {
            throw new IllegalStateException("创建数据库失败，请确认 MySQL 已启动且 root 密码为 414290", ex);
        }

        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS users ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "username VARCHAR(50) NOT NULL UNIQUE,"
                    + "password VARCHAR(100) NOT NULL,"
                    + "real_name VARCHAR(50),"
                    + "gender VARCHAR(10),"
                    + "age INT,"
                    + "phone VARCHAR(30),"
                    + "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP"
                    + ") ENGINE=InnoDB DEFAULT CHARSET=utf8");

            statement.executeUpdate("CREATE TABLE IF NOT EXISTS health_records ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "user_id INT NOT NULL,"
                    + "weight DOUBLE NOT NULL,"
                    + "height DOUBLE,"
                    + "systolic_pressure INT NOT NULL,"
                    + "diastolic_pressure INT NOT NULL,"
                    + "heart_rate INT NOT NULL,"
                    + "temperature DOUBLE NOT NULL,"
                    + "sleep_hours DOUBLE,"
                    + "exercise_minutes INT,"
                    + "mood VARCHAR(20),"
                    + "remark VARCHAR(255),"
                    + "record_date DATE NOT NULL,"
                    + "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,"
                    + "CONSTRAINT fk_health_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE"
                    + ") ENGINE=InnoDB DEFAULT CHARSET=utf8");

            addColumnIfMissing(statement, "height", "DOUBLE");
            addColumnIfMissing(statement, "sleep_hours", "DOUBLE");
            addColumnIfMissing(statement, "exercise_minutes", "INT");
            addColumnIfMissing(statement, "mood", "VARCHAR(20)");
        } catch (SQLException ex) {
            throw new IllegalStateException("初始化数据表失败", ex);
        }
    }

    private static void addColumnIfMissing(Statement statement, String columnName, String columnDefinition) throws SQLException {
        try {
            statement.executeUpdate("ALTER TABLE health_records ADD COLUMN " + columnName + " " + columnDefinition);
        } catch (SQLException ex) {
            if (ex.getErrorCode() != 1060) {
                throw ex;
            }
        }
    }
}