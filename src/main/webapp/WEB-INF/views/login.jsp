<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>用户登录 - 健康管理系统</title>
    <style>
        * { box-sizing: border-box; }
        body.login-body {
            margin: 0;
            min-height: 100vh;
            font-family: "Microsoft YaHei", Arial, sans-serif;
            color: #172033;
            background: linear-gradient(135deg, #eef5ff 0%, #f8fbff 48%, #eefcf5 100%);
        }
        .login-page {
            width: min(1120px, calc(100% - 48px));
            min-height: 100vh;
            margin: 0 auto;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 40px 0;
        }
        .login-card {
            width: 100%;
            display: grid;
            grid-template-columns: 1.15fr .85fr;
            overflow: hidden;
            border-radius: 30px;
            background: #fff;
            box-shadow: 0 30px 80px rgba(15, 23, 42, .16);
            border: 1px solid rgba(226, 232, 240, .95);
        }
        .login-intro {
            position: relative;
            min-height: 560px;
            padding: 48px;
            color: #fff;
            background:
                radial-gradient(circle at 18% 16%, rgba(125, 211, 252, .58), transparent 28%),
                radial-gradient(circle at 86% 78%, rgba(34, 197, 94, .32), transparent 28%),
                linear-gradient(135deg, #1d4ed8 0%, #0f172a 75%);
        }
        .system-name {
            display: flex;
            align-items: center;
            gap: 12px;
            margin-bottom: 54px;
            font-weight: 800;
        }
        .system-name span {
            width: 44px;
            height: 44px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border-radius: 15px;
            background: rgba(255, 255, 255, .16);
            border: 1px solid rgba(255, 255, 255, .22);
            font-size: 20px;
        }
        .login-intro h1 {
            margin: 0;
            max-width: 610px;
            font-size: 46px;
            line-height: 1.15;
            letter-spacing: -1.5px;
        }
        .login-intro p {
            max-width: 620px;
            margin: 22px 0 0;
            color: #dbeafe;
            font-size: 16px;
            line-height: 1.9;
        }
        .feature-list {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 14px;
            margin-top: 42px;
        }
        .feature-list div {
            padding: 18px;
            border-radius: 20px;
            background: rgba(255, 255, 255, .12);
            border: 1px solid rgba(255, 255, 255, .18);
        }
        .feature-list strong,
        .feature-list small { display: block; }
        .feature-list strong { font-size: 22px; }
        .feature-list small { margin-top: 8px; color: #bfdbfe; }
        .login-form-panel {
            padding: 54px 48px;
            display: flex;
            flex-direction: column;
            justify-content: center;
            background: linear-gradient(180deg, #ffffff 0%, #f8fbff 100%);
        }
        .login-form-panel h2 {
            margin: 0;
            font-size: 34px;
            color: #0f172a;
        }
        .login-form-panel .desc {
            margin: 12px 0 28px;
            color: #64748b;
            line-height: 1.8;
        }
        .form-row { margin-bottom: 18px; }
        .form-row label {
            display: block;
            margin-bottom: 8px;
            color: #334155;
            font-weight: 800;
            font-size: 14px;
        }
        .form-row input {
            width: 100%;
            height: 50px;
            padding: 0 15px;
            border: 1px solid #dbe3ef;
            border-radius: 15px;
            background: #fff;
            outline: none;
            font-size: 14px;
        }
        .form-row input:focus {
            border-color: #2563eb;
            box-shadow: 0 0 0 4px rgba(37, 99, 235, .10);
        }
        .login-submit {
            width: 100%;
            height: 52px;
            border: 0;
            border-radius: 15px;
            color: #fff;
            cursor: pointer;
            font-weight: 900;
            font-size: 15px;
            background: linear-gradient(135deg, #2563eb, #1d4ed8);
            box-shadow: 0 15px 28px rgba(37, 99, 235, .26);
        }
        .login-register {
            height: 48px;
            margin-top: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-radius: 15px;
            text-decoration: none;
            color: #1d4ed8;
            background: #eff6ff;
            font-weight: 900;
            border: 1px solid #dbeafe;
        }
        .message,
        .error {
            padding: 12px 14px;
            border-radius: 14px;
            margin-bottom: 16px;
            font-weight: 800;
        }
        .message { background: #ecfdf5; color: #047857; border: 1px solid #bbf7d0; }
        .error { background: #fef2f2; color: #b91c1c; border: 1px solid #fecaca; }
        .login-tips {
            margin-top: 24px;
            padding: 16px;
            border-radius: 18px;
            background: #f1f5f9;
            color: #64748b;
            line-height: 1.8;
            font-size: 13px;
        }
        @media (max-width: 900px) {
            .login-card { grid-template-columns: 1fr; }
            .login-intro { min-height: auto; padding: 34px; }
            .login-intro h1 { font-size: 34px; }
            .feature-list { grid-template-columns: 1fr; }
            .login-form-panel { padding: 34px; }
        }
    </style>
</head>
<body class="login-body">
<div class="login-page">
    <div class="login-card">
        <section class="login-intro">
            <div class="system-name">
                <span>健</span>
                <div>个人健康管理系统</div>
            </div>
            <h1>清晰记录健康数据，直观看见身体变化</h1>
            <p>
                系统支持健康档案管理、身体指标分析、健康评分、风险等级判断和个人信息维护，
                用更直观的方式展示体重、血压、心率、体温、睡眠和运动情况。
            </p>
            <div class="feature-list">
                <div><strong>档案</strong><small>健康记录增删改查</small></div>
                <div><strong>分析</strong><small>评分与风险等级</small></div>
                <div><strong>统计</strong><small>数据汇总和趋势查看</small></div>
            </div>
        </section>

        <section class="login-form-panel">
            <h2>用户登录</h2>
            <p class="desc">登录后进入健康数据管理页面，查看和维护个人健康档案。</p>

            <c:if test="${not empty message}"><div class="message">${message}</div></c:if>
            <c:if test="${not empty error}"><div class="error">${error}</div></c:if>

            <form method="post" action="${pageContext.request.contextPath}/login">
                <div class="form-row">
                    <label>用户名</label>
                    <input type="text" name="username" placeholder="请输入用户名" required>
                </div>
                <div class="form-row">
                    <label>密码</label>
                    <input type="password" name="password" placeholder="请输入密码" required>
                </div>
                <button type="submit" class="login-submit">登录系统</button>
                <a class="login-register" href="${pageContext.request.contextPath}/register">没有账号？去注册</a>
            </form>

            <div class="login-tips">
                首次使用请先注册账号。注册后可以录入健康记录，系统会自动计算身体指标和健康状态。
            </div>
        </section>
    </div>
</div>
</body>
</html>