<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>个人中心 - 健康管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<div class="header">
    <div class="brand">健康管理系统</div>
    <div class="nav"><span>当前用户：${sessionScope.loginUser.username}</span><a href="${pageContext.request.contextPath}/health/list">健康驾驶舱</a><a class="active" href="${pageContext.request.contextPath}/profile">个人信息</a><a href="${pageContext.request.contextPath}/logout">退出</a></div>
</div>
<div class="container">
    <div class="page-hero">
        <div class="hero-card"><h1>个人中心</h1><p>维护基础身份信息和登录密码，保证健康档案归属清晰、数据安全可控。</p></div>
        <div class="score-card"><div><div class="subtle">当前账号</div><div class="score-value" style="font-size:34px">${sessionScope.loginUser.username}</div><div class="score-label">健康数据独立归档</div></div></div>
    </div>
    <div class="layout-grid">
        <div class="card"><div class="card-title"><h2>个人基本信息</h2></div>
            <c:if test="${not empty message}"><div class="message">${message}</div></c:if>
            <form method="post" action="${pageContext.request.contextPath}/profile">
                <div class="form-grid">
                    <div class="form-row"><label>用户名</label><input type="text" value="${sessionScope.loginUser.username}" readonly></div>
                    <div class="form-row"><label>姓名</label><input type="text" name="realName" value="${sessionScope.loginUser.realName}"></div>
                    <div class="form-row"><label>性别</label><select name="gender"><option value="${sessionScope.loginUser.gender}">${empty sessionScope.loginUser.gender ? '请选择' : sessionScope.loginUser.gender}</option><option value="男">男</option><option value="女">女</option></select></div>
                    <div class="form-row"><label>年龄</label><input type="number" name="age" value="${sessionScope.loginUser.age}"></div>
                    <div class="form-row"><label>电话</label><input type="text" name="phone" value="${sessionScope.loginUser.phone}"></div>
                </div>
                <button type="submit">保存个人信息</button>
            </form>
        </div>
        <div class="card"><div class="card-title"><h2>修改登录密码</h2></div>
            <c:if test="${not empty passwordMessage}"><div class="message">${passwordMessage}</div></c:if>
            <c:if test="${not empty passwordError}"><div class="error">${passwordError}</div></c:if>
            <form method="post" action="${pageContext.request.contextPath}/profile/password">
                <div class="form-row"><label>原密码</label><input type="password" name="oldPassword" required></div>
                <div class="form-row"><label>新密码</label><input type="password" name="newPassword" required></div>
                <div class="form-row"><label>确认新密码</label><input type="password" name="confirmPassword" required></div>
                <button type="submit">修改密码</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>