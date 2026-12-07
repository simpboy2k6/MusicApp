package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.music.dao.UserDAO;
import com.music.model.User;
import com.music.util.WebUtil;

/**
 * Phụ trách: A.
 * GET  /register -> form đăng ký (register.jsp)
 * POST /register -> kiểm tra dữ liệu, tên đăng nhập chưa có thì UserDAO.insert, xong chuyển về /login
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final int ER_DUP_ENTRY = 1062;
    private final UserDAO userDAO = new UserDAO();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("currentUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = WebUtil.trim(req.getParameter("username"));
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");
        String confirm = req.getParameter("confirm") == null ? "" : req.getParameter("confirm");
        String fullName = WebUtil.trim(req.getParameter("fullName"));
        String email = WebUtil.trim(req.getParameter("email"));
        try {
            String error = null;
            if (!username.matches("[A-Za-z0-9_]{3,50}")) {
                error = "Tên đăng nhập dài 3–50 ký tự, chỉ gồm chữ không dấu, số và dấu _.";
            } else if (password.length() < 6) {
                error = "Mật khẩu tối thiểu 6 ký tự.";
            } else if (!password.equals(confirm)) {
                error = "Hai mật khẩu không khớp.";
            } else if (fullName.length() > 100) {
                error = "Họ tên tối đa 100 ký tự.";
            } else if (!email.isEmpty() && !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                error = "Email không hợp lệ.";
            } else if (userDAO.existsUsername(username)) {
                error = "Tên đăng nhập \"" + username + "\" đã có người dùng.";
            }
            if (error != null) {
                req.setAttribute("error", error);   // register.jsp tự giữ lại các ô đã nhập
                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
                return;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setFullName(fullName);
            user.setEmail(email);
            user.setRole(User.ROLE_USER);
            userDAO.insert(user);
        } catch (SQLException e) {
            if (e.getErrorCode() == ER_DUP_ENTRY) {   // 2 người đăng ký cùng tên cùng lúc
                req.setAttribute("error", "Tên đăng nhập \"" + username + "\" đã có người dùng.");
                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
                return;
            }
            throw new ServletException(e);
        }

        req.getSession().setAttribute("flash", "Đăng ký thành công. Mời bạn đăng nhập.");
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
