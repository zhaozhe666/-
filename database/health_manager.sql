CREATE DATABASE IF NOT EXISTS health_manager DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE health_manager;

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    gender VARCHAR(10),
    age INT,
    phone VARCHAR(30),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE IF NOT EXISTS health_records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    weight DOUBLE NOT NULL,
    height DOUBLE,
    systolic_pressure INT NOT NULL,
    diastolic_pressure INT NOT NULL,
    heart_rate INT NOT NULL,
    temperature DOUBLE NOT NULL,
    sleep_hours DOUBLE,
    exercise_minutes INT,
    mood VARCHAR(20),
    remark VARCHAR(255),
    record_date DATE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_health_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 如果是旧数据库，项目启动时会自动补充 height、sleep_hours、exercise_minutes、mood 字段。