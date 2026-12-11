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
 * Phụ trách: Khoa. Nằm dưới /user/* nên AuthFilter đã bắt đăng nhập.
 * GET  /user/profile                   -> trang hồ sơ (profile.jsp), dữ liệu: profile
 * POST /user/profile action=update     -> sửa họ tên, email
 * POST /user/profile action=password   -> đổi mật khẩu (phải nhập đúng mật khẩu cũ)
 */
@WebServlet("/user/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User current = (User) req.getSession().getAttribute("currentUser");
        try {
            User profile = userDAO.findById(current.getId());   // đọc lại từ CSDL cho mới nhất
            if (profile == null) {                                 // tài khoản đã bị admin xóa
                req.getSession().invalidate();
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }
            req.setAttribute("profile", profile);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User current = (User) session.getAttribute("currentUser");
        String action = req.getParameter("action");
        try {
            if ("update".equals(action)) {
                String fullName = WebUtil.trim(req.getParameter("fullName"));
                String email = WebUtil.trim(req.getParameter("email"));
                if (fullName.length() > 100) {
                    session.setAttribute("flashError", "Họ tên tối đa 100 ký tự.");
                } else if (!email.isEmpty() && !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                    session.setAttribute("flashError", "Email không hợp lệ.");
                } else {
                    current.setFullName(fullName);   // sửa luôn đối tượng trong session
                    current.setEmail(email);
                    userDAO.updateProfile(current);
                    session.setAttribute("flash", "Đã lưu thông tin cá nhân.");
                }

            } else if ("password".equals(action)) {
                String oldPassword = req.getParameter("oldPassword");
                String newPassword = req.getParameter("newPassword") == null ? "" : req.getParameter("newPassword");
                String confirm = req.getParameter("confirm");
                if (!userDAO.checkPassword(current.getId(), oldPassword)) {
                    session.setAttribute("flashError", "Mật khẩu cũ không đúng.");
                } else if (newPassword.length() < 6) {
                    session.setAttribute("flashError", "Mật khẩu mới tối thiểu 6 ký tự.");
                } else if (!newPassword.equals(confirm)) {
                    session.setAttribute("flashError", "Hai mật khẩu mới không khớp.");
                } else {
                    userDAO.updatePassword(current.getId(), newPassword);
                    session.setAttribute("flash", "Đã đổi mật khẩu.");
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/user/profile");
    }
}