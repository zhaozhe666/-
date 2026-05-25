package com.jiankang.web;

import com.jiankang.dao.HealthRecordDao;
import com.jiankang.model.HealthRecord;
import com.jiankang.model.User;
import com.jiankang.service.HealthAnalyticsService;
import com.jiankang.service.HealthCheckService;
import com.jiankang.util.NumberUtil;
import com.jiankang.util.StringUtil;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/health/list", "/health/add", "/health/edit", "/health/delete"})
public class HealthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HealthRecordDao recordDao = new HealthRecordDao();
    private final HealthCheckService checkService = new HealthCheckService();
    private final HealthAnalyticsService analyticsService = new HealthAnalyticsService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String path = request.getServletPath();
            if ("/health/list".equals(path)) {
                list(request, response);
            } else if ("/health/add".equals(path)) {
                request.setAttribute("record", defaultRecord());
                request.getRequestDispatcher("/WEB-INF/views/health-form.jsp").forward(request, response);
            } else if ("/health/edit".equals(path)) {
                editForm(request, response);
            } else if ("/health/delete".equals(path)) {
                delete(request, response);
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String path = request.getServletPath();
            if ("/health/add".equals(path)) {
                save(request, response, false);
            } else if ("/health/edit".equals(path)) {
                save(request, response, true);
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        User user = currentUser(request);
        Date startDate = parseDate(request.getParameter("startDate"));
        Date endDate = parseDate(request.getParameter("endDate"));
        List<HealthRecord> records = recordDao.findByUser(user.getId(), startDate, endDate);
        request.setAttribute("records", records);
        request.setAttribute("summary", analyticsService.summarize(records));
        Object message = request.getSession().getAttribute("message");
        if (message != null) {
            request.setAttribute("message", message);
            request.getSession().removeAttribute("message");
        }
        request.setAttribute("startDate", request.getParameter("startDate"));
        request.setAttribute("endDate", request.getParameter("endDate"));
        request.getRequestDispatcher("/WEB-INF/views/health-list.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        HealthRecord record = recordDao.findById(NumberUtil.parseInt(request.getParameter("id"), 0), currentUser(request).getId());
        if (record == null) {
            response.sendRedirect(request.getContextPath() + "/health/list");
            return;
        }
        request.setAttribute("record", record);
        request.getRequestDispatcher("/WEB-INF/views/health-form.jsp").forward(request, response);
    }

    private void save(HttpServletRequest request, HttpServletResponse response, boolean update) throws ServletException, IOException, SQLException {
        User user = currentUser(request);
        HealthRecord record = buildRecord(request, user.getId());
        String error = validate(record);
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("record", record);
            request.getRequestDispatcher("/WEB-INF/views/health-form.jsp").forward(request, response);
            return;
        }
        if (update) {
            recordDao.update(record);
            request.getSession().setAttribute("message", "健康记录修改成功，" + checkService.evaluate(record));
        } else {
            recordDao.insert(record);
            request.getSession().setAttribute("message", "健康记录保存成功，" + checkService.evaluate(record));
        }
        response.sendRedirect(request.getContextPath() + "/health/list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
        recordDao.delete(NumberUtil.parseInt(request.getParameter("id"), 0), currentUser(request).getId());
        request.getSession().setAttribute("message", "健康记录已删除");
        response.sendRedirect(request.getContextPath() + "/health/list");
    }

    private HealthRecord buildRecord(HttpServletRequest request, Integer userId) {
        HealthRecord record = new HealthRecord();
        record.setId(NumberUtil.parseInt(request.getParameter("id"), null));
        record.setUserId(userId);
        record.setWeight(NumberUtil.parseDouble(request.getParameter("weight"), null));
        record.setHeight(NumberUtil.parseDouble(request.getParameter("height"), null));
        record.setSystolicPressure(NumberUtil.parseInt(request.getParameter("systolicPressure"), null));
        record.setDiastolicPressure(NumberUtil.parseInt(request.getParameter("diastolicPressure"), null));
        record.setHeartRate(NumberUtil.parseInt(request.getParameter("heartRate"), null));
        record.setTemperature(NumberUtil.parseDouble(request.getParameter("temperature"), null));
        record.setSleepHours(NumberUtil.parseDouble(request.getParameter("sleepHours"), null));
        record.setExerciseMinutes(NumberUtil.parseInt(request.getParameter("exerciseMinutes"), null));
        record.setMood(StringUtil.trim(request.getParameter("mood")));
        record.setRemark(StringUtil.trim(request.getParameter("remark")));
        Date date = parseDate(request.getParameter("recordDate"));
        record.setRecordDate(date == null ? Date.valueOf(LocalDate.now()) : date);
        return record;
    }

    private String validate(HealthRecord record) {
        if (record.getWeight() == null || record.getSystolicPressure() == null || record.getDiastolicPressure() == null
                || record.getHeartRate() == null || record.getTemperature() == null || record.getRecordDate() == null) {
            return "请完整填写体重、血压、心率、体温和日期";
        }
        if (record.getWeight() <= 0 || record.getSystolicPressure() <= 0 || record.getDiastolicPressure() <= 0
                || record.getHeartRate() <= 0 || record.getTemperature() <= 0) {
            return "健康数据必须为正数";
        }
        if ((record.getHeight() != null && record.getHeight() <= 0)
                || (record.getSleepHours() != null && record.getSleepHours() < 0)
                || (record.getExerciseMinutes() != null && record.getExerciseMinutes() < 0)) {
            return "身高、睡眠和运动数据不能为负数";
        }
        return null;
    }

    private HealthRecord defaultRecord() {
        HealthRecord record = new HealthRecord();
        record.setRecordDate(Date.valueOf(LocalDate.now()));
        return record;
    }

    private Date parseDate(String value) {
        try {
            return StringUtil.isBlank(value) ? null : Date.valueOf(value.trim());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getSession().getAttribute("loginUser");
    }
}