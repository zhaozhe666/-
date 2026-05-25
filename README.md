# 个人健康数据管理系统

基于 Java Web 的个人健康管理系统，采用 MVC 分层架构。

## 技术栈

| 项目 | 说明 |
|------|------|
| IDE | MyEclipse / Eclipse |
| JDK | Java 21 |
| Web 服务器 | Apache Tomcat 10.1.52 |
| 数据库 | MySQL 8.0 |
| 前端 | JSP + EL 表达式 + 自定义 JSTL 标签 |
| 后端 | Servlet + JavaBean + JDBC |
| 设计模式 | MVC |

## 功能模块

### 用户登录注册
- 用户注册、登录、退出
- 密码校验（至少3位）、用户名重复校验
- LoginFilter 拦截未登录用户

### 健康数据录入
- 支持录入：体重、身高、血压、心率、体温、睡眠、运动、心情、备注
- 表单验证：必填项检查、正数校验、负数校验
- 保存后自动生成健康提示

### 健康驾驶舱
- 综合健康评分
- BMI 自动计算与等级判断
- 血压、心率、体温等级判断
- 风险等级：优秀、关注、预警、高危
- 统计卡片：记录总数、平均体重、平均BMI、预警/高危数量

### 健康数据管理
- 列表展示所有健康记录
- 支持修改、删除操作
- 按日期范围查询历史数据

### 个人信息管理
- 修改姓名、性别、年龄、电话
- 修改登录密码（验证原密码）

## 数据库设计

数据库名称：`health_manager`（启动时自动创建）

### users 用户表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT, 主键, 自增 | 用户编号 |
| username | VARCHAR(50), UNIQUE | 用户名 |
| password | VARCHAR(100) | 登录密码 |
| real_name | VARCHAR(50) | 真实姓名 |
| gender | VARCHAR(10) | 性别 |
| age | INT | 年龄 |
| phone | VARCHAR(30) | 电话 |
| created_at | TIMESTAMP | 注册时间 |

### health_records 健康记录表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT, 主键, 自增 | 记录编号 |
| user_id | INT, 外键 | 所属用户 |
| weight | DOUBLE | 体重(kg) |
| height | DOUBLE | 身高(cm) |
| systolic_pressure | INT | 收缩压 |
| diastolic_pressure | INT | 舒张压 |
| heart_rate | INT | 心率 |
| temperature | DOUBLE | 体温 |
| sleep_hours | DOUBLE | 睡眠时长 |
| exercise_minutes | INT | 运动分钟 |
| mood | VARCHAR(20) | 心情状态 |
| remark | VARCHAR(255) | 备注 |
| record_date | DATE | 记录日期 |
| created_at | TIMESTAMP | 创建时间 |

## 运行方式

1. 安装 MySQL，确保 root 密码为 `414290`
2. 用 MyEclipse / Eclipse 导入项目
3. 配置 Tomcat 10.1.52
4. 启动项目，访问 http://localhost:8080/jiankang/
5. 数据库和表会自动创建

## 项目结构

```
jiankang/
├── src/main/java/com/jiankang/
│   ├── web/          — Servlet 控制器
│   ├── dao/          — 数据库访问
│   ├── model/        — JavaBean 实体类
│   ├── service/      — 业务逻辑
│   ├── util/         — 工具类
│   └── tag/          — 自定义 JSP 标签
├── src/main/webapp/
│   ├── WEB-INF/views/ — JSP 页面
│   ├── WEB-INF/lib/  — MySQL 驱动
│   └── assets/       — CSS 样式
└── database/         — SQL 初始化脚本
```
