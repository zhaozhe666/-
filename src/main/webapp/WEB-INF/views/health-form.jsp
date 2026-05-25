<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>健康档案维护 - 健康管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<div class="header">
    <div class="brand">健康管理系统</div>
    <div class="nav">
        <span>当前用户：${sessionScope.loginUser.username}</span>
        <a href="${pageContext.request.contextPath}/health/list">健康驾驶舱</a>
        <a href="${pageContext.request.contextPath}/profile">个人信息</a>
        <a href="${pageContext.request.contextPath}/logout">退出</a>
    </div>
</div>

<div class="container">
    <div class="form-shell">
        <div class="card">
            <div class="card-title">
                <div>
                    <h2>${empty record.id ? '新增健康档案' : '编辑健康档案'}</h2>
                    <div class="subtle">录入越完整，健康评分和风险分级越准确。</div>
                </div>
                <a class="btn ghost" href="${pageContext.request.contextPath}/health/list">返回驾驶舱</a>
            </div>
            <c:if test="${not empty error}"><div class="error">${error}</div></c:if>
            <form method="post" action="${pageContext.request.contextPath}${empty record.id ? '/health/add' : '/health/edit'}">
                <input type="hidden" name="id" value="${record.id}">
                <div class="form-grid three">
                    <div class="form-row"><label>记录日期</label><input type="date" name="recordDate" value="${record.recordDate}" required></div>
                    <div class="form-row"><label>体重 kg</label><input type="number" step="0.1" name="weight" value="${record.weight}" required></div>
                    <div class="form-row"><label>身高 cm</label><input type="number" step="0.1" name="height" value="${record.height}" placeholder="如 170"></div>
                    <div class="form-row"><label>收缩压 mmHg</label><input type="number" name="systolicPressure" value="${record.systolicPressure}" required></div>
                    <div class="form-row"><label>舒张压 mmHg</label><input type="number" name="diastolicPressure" value="${record.diastolicPressure}" required></div>
                    <div class="form-row"><label>心率 次/分</label><input type="number" name="heartRate" value="${record.heartRate}" required></div>
                    <div class="form-row"><label>体温 ℃</label><input type="number" step="0.1" name="temperature" value="${record.temperature}" required></div>
                    <div class="form-row"><label>睡眠时长 h</label><input type="number" step="0.1" name="sleepHours" value="${record.sleepHours}" placeholder="如 7.5"></div>
                    <div class="form-row"><label>运动分钟</label><input type="number" name="exerciseMinutes" value="${record.exerciseMinutes}" placeholder="如 30"></div>
                    <div class="form-row"><label>心情状态</label><select name="mood"><option value="${record.mood}">${empty record.mood ? '请选择' : record.mood}</option><option value="良好">良好</option><option value="一般">一般</option><option value="疲惫">疲惫</option><option value="焦虑">焦虑</option></select></div>
                    <div class="form-row full"><label>备注</label><textarea name="remark" placeholder="可填写饮食、用药、症状或其他说明">${record.remark}</textarea></div>
                </div>
                <div class="actions"><button type="submit">保存健康档案</button><a class="btn secondary" href="${pageContext.request.contextPath}/health/list">取消</a></div>
            </form>
        </div>
        <div class="tips">
            <h3>高级功能说明</h3>
            <ul>
                <li>填写身高后自动计算 BMI 和体型等级。</li>
                <li>系统根据血压、心率、体温、睡眠、运动生成健康评分。</li>
                <li>健康驾驶舱会自动统计优秀、预警、高危记录。</li>
                <li>建议每天固定时间记录，便于观察趋势。</li>
            </ul>
        </div>
    </div>
</div>
</body>
</html>