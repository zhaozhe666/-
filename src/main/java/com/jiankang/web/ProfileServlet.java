package com.jiankang.web;

import com.jiankang.dao.UserDao;
import com.jiankang.model.User;
import com.jiankang.util.NumberUtil;
import com.jiankang.util.StringUtil;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/profile", "/profile/password"})
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            if ("/profile/password".equals(request.getServletPath())) {
                updatePassword(request, response);
            } else {
                updateProfile(request, response);
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        User loginUser = currentUser(request);
        User user = new User();
        user.setId(loginUser.getId());
        user.setRealName(StringUtil.trim(request.getParameter("realName")));
        user.setGender(StringUtil.trim(request.getParameter("gender")));
        user.setAge(NumberUtil.parseInt(request.getParameter("age"), null));
        user.setPhone(StringUtil.trim(request.getParameter("phone")));
        userDao.updateProfile(user);
        User refreshed = userDao.findById(loginUser.getId());
        request.getSession().setAttribute("loginUser", refreshed);
        request.setAttribute("message", "个人信息修改成功");
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }

    private void updatePassword(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        User loginUser = currentUser(request);
        String oldPassword = StringUtil.trim(request.getParameter("oldPassword"));
        String newPassword = StringUtil.trim(request.getParameter("newPassword"));
        String confirmPassword = StringUtil.trim(request.getParameter("confirmPassword"));
        if (StringUtil.isBlank(oldPassword) || StringUtil.isBlank(newPassword)) {
            request.setAttribute("passwordError", "原密码和新密码不能为空");
        } else if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("passwordError", "两次输入的新密码不一致");
        } else if (newPassword.length() < 3) {
            request.setAttribute("passwordError", "新密码至少 3 位");
        } else if (userDao.updatePassword(loginUser.getId(), oldPassword, newPassword)) {
            request.setAttribute("passwordMessage", "登录密码修改成功");
        } else {
            request.setAttribute("passwordError", "原密码错误");
        }
        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }

    private User currentUser(HttpServletRequest request) {
        return (User) request.getSession().getAttribute("loginUser");
    }
}