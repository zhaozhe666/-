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

@WebServlet(urlPatterns = {"/login", "/register", "/logout"})
public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/logout".equals(path)) {
            request.getSession().invalidate();
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views" + path + ".jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            if ("/login".equals(request.getServletPath())) {
                login(request, response);
            } else {
                register(request, response);
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        String username = StringUtil.trim(request.getParameter("username"));
        String password = StringUtil.trim(request.getParameter("password"));
        if (StringUtil.isBlank(username) || StringUtil.isBlank(password)) {
            request.setAttribute("error", "用户名和密码不能为空");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        User user = userDao.findByUsernameAndPassword(username, password);
        if (user == null) {
            request.setAttribute("error", "用户名或密码错误");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        request.getSession().setAttribute("loginUser", user);
        response.sendRedirect(request.getContextPath() + "/health/list");
    }

    private void register(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        User user = new User();
        user.setUsername(StringUtil.trim(request.getParameter("username")));
        user.setPassword(StringUtil.trim(request.getParameter("password")));
        user.setRealName(StringUtil.trim(request.getParameter("realName")));
        user.setGender(StringUtil.trim(request.getParameter("gender")));
        user.setAge(NumberUtil.parseInt(request.getParameter("age"), null));
        user.setPhone(StringUtil.trim(request.getParameter("phone")));

        if (StringUtil.isBlank(user.getUsername()) || StringUtil.isBlank(user.getPassword())) {
            request.setAttribute("error", "用户名和密码不能为空");
            request.setAttribute("user", user);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }
        if (user.getPassword().length() < 3) {
            request.setAttribute("error", "密码至少 3 位");
            request.setAttribute("user", user);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }
        if (userDao.existsByUsername(user.getUsername())) {
            request.setAttribute("error", "用户名已存在");
            request.setAttribute("user", user);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }
        userDao.insert(user);
        request.setAttribute("message", "注册成功，请登录");
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
}