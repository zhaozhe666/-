<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>健康驾驶舱 - 健康管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<div class="header">
    <div class="brand">健康管理系统</div>
    <div class="nav">
        <span>当前用户：${sessionScope.loginUser.username}</span>
        <a class="active" href="${pageContext.request.contextPath}/health/list">健康驾驶舱</a>
        <a href="${pageContext.request.contextPath}/profile">个人信息</a>
        <a href="${pageContext.request.contextPath}/logout">退出</a>
    </div>
</div>

<div class="container">
    <div class="page-hero">
        <div class="hero-card">
            <h1>个人健康数据驾驶舱</h1>
            <p>整合体重、BMI、血压、心率、体温、睡眠和运动数据，自动生成健康评分与风险等级，让课程设计从“表格系统”升级为完整健康管理平台。</p>
            <div class="actions">
                <a class="btn" href="${pageContext.request.contextPath}/health/add">新增今日健康档案</a>
                <a class="btn ghost" href="${pageContext.request.contextPath}/profile">维护个人资料</a>
            </div>
        </div>
        <div class="score-card">
            <div>
                <div class="subtle">综合健康评分</div>
                <div class="score-value">${summary.averageScore}</div>
                <div class="score-label">基于当前筛选范围内所有记录计算</div>
                <div class="progress"><span style="width:${summary.averageScoreWidth}%"></span></div>
            </div>
            <c:if test="${not empty summary.latestRecord}">
                <div class="side-item">
                    <b>最近一次评估：${summary.latestRecord.riskLevel}</b>
                    <span class="subtle">${summary.latestRecord.recordDate}，BMI ${summary.latestRecord.bmi}，血压 ${summary.latestRecord.pressureLevel}</span>
                </div>
            </c:if>
        </div>
    </div>

    <c:if test="${not empty message}"><div class="message">${message}</div></c:if>

    <div class="stats-grid">
        <div class="stat-card"><div class="label">记录总数</div><div class="value">${summary.totalCount}</div><div class="hint">当前用户健康档案</div></div>
        <div class="stat-card"><div class="label">平均体重</div><div class="value">${summary.averageWeight}</div><div class="hint">kg</div></div>
        <div class="stat-card"><div class="label">平均 BMI</div><div class="value">${summary.averageBmi}</div><div class="hint">身体质量指数</div></div>
        <div class="stat-card"><div class="label">预警/高危</div><div class="value">${summary.warningCount}/${summary.highRiskCount}</div><div class="hint">需要重点关注</div></div>
    </div>

    <div class="layout-grid">
        <div class="card">
            <div class="card-title">
                <div>
                    <h2>健康记录分析</h2>
                    <div class="subtle">支持日期筛选、风险分级、BMI 与核心指标状态展示</div>
                </div>
            </div>

            <form class="search-form" method="get" action="${pageContext.request.contextPath}/health/list">
                <div class="form-row"><label>开始日期</label><input type="date" name="startDate" value="${startDate}"></div>
                <div class="form-row"><label>结束日期</label><input type="date" name="endDate" value="${endDate}"></div>
                <button type="submit">智能筛选</button>
                <a class="btn secondary" href="${pageContext.request.contextPath}/health/list">重置</a>
            </form>

            <div class="table-wrap">
                <table class="table">
                    <thead>
                    <tr>
                        <th>日期</th>
                        <th>健康评分</th>
                        <th>BMI</th>
                        <th>血压</th>
                        <th>心率/体温</th>
                        <th>生活方式</th>
                        <th>备注</th>
                        <th>操作</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${records}" var="record">
                        <tr>
                            <td><div class="metric-main">${record.recordDate}</div><div class="metric-sub">档案编号 #${record.id}</div></td>
                            <td><span class="badge ${record.riskClass}">${record.riskLevel}</span><div class="metric-sub">${record.healthScore} 分</div></td>
                            <td><div class="metric-main">${record.bmi}</div><div class="metric-sub">${record.bmiLevel} · ${record.weight}kg</div></td>
                            <td><div class="metric-main">${record.systolicPressure}/${record.diastolicPressure}</div><div class="metric-sub">${record.pressureLevel}</div></td>
                            <td><div class="metric-main">${record.heartRate} 次/分</div><div class="metric-sub">${record.heartRateLevel} · ${record.temperatureLevel}</div></td>
                            <td><div class="metric-main">睡眠 ${record.sleepHours}h</div><div class="metric-sub">运动 ${record.exerciseMinutes} 分钟 · ${record.mood}</div></td>
                            <td>${record.remark}</td>
                            <td>
                                <a class="btn secondary" href="${pageContext.request.contextPath}/health/edit?id=${record.id}">编辑</a>
                                <a class="btn danger" href="${pageContext.request.contextPath}/health/delete?id=${record.id}" onclick="return confirm('确定删除这条健康档案吗？')">删除</a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty records}">
                        <tr><td colspan="8"><div class="empty-state"><strong>暂无健康档案</strong>点击“新增今日健康档案”开始记录第一条数据。</div></td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </div>

        <div class="card">
            <div class="card-title"><h2>健康洞察</h2></div>
            <div class="side-list">
                <div class="side-item"><b>优秀记录</b><span class="badge success">${summary.excellentCount} 条</span><div class="subtle">评分 85 分以上</div></div>
                <div class="side-item"><b>稳定记录</b><span class="badge info">${summary.stableCount} 条</span><div class="subtle">整体指标相对稳定</div></div>
                <div class="side-item"><b>预警记录</b><span class="badge warning">${summary.warningCount} 条</span><div class="subtle">建议复测并关注变化</div></div>
                <div class="side-item"><b>高危记录</b><span class="badge danger">${summary.highRiskCount} 条</span><div class="subtle">血压、体温或综合评分异常</div></div>
            </div>
        </div>
    </div>
</div>
</body>
</html>