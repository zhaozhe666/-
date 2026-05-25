<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户注册 - 健康管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<div class="container">
    <div class="form-shell">
        <div class="card">
            <div class="card-title"><div><h2>创建健康管理账号</h2><div class="subtle">注册后即可录入健康档案并查看智能分析结果。</div></div></div>
            <c:if test="${not empty error}"><div class="error">${error}</div></c:if>
            <form method="post" action="${pageContext.request.contextPath}/register">
                <div class="form-grid">
                    <div class="form-row"><label>用户名</label><input type="text" name="username" value="${user.username}" required></div>
                    <div class="form-row"><label>密码</label><input type="password" name="password" required></div>
                    <div class="form-row"><label>姓名</label><input type="text" name="realName" value="${user.realName}"></div>
                    <div class="form-row"><label>性别</label><select name="gender"><option value="">请选择</option><option value="男">男</option><option value="女">女</option></select></div>
                    <div class="form-row"><label>年龄</label><input type="number" name="age" value="${user.age}"></div>
                    <div class="form-row"><label>电话</label><input type="text" name="phone" value="${user.phone}"></div>
                </div>
                <div class="actions"><button type="submit">注册账号</button><a class="btn secondary" href="${pageContext.request.contextPath}/login">返回登录</a></div>
            </form>
        </div>
        <div class="tips"><h3>系统能力</h3><ul><li>个人健康记录独立管理</li><li>自动生成 BMI 与风险等级</li><li>支持血压、体温、心率综合评分</li><li>适合作为课程设计功能展示</li></ul></div>
    </div>
</div>
</body>
</html>