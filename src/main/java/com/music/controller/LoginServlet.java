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
 * Đăng nhập. Đã chạy được để cả nhóm vào được trang admin ngay từ đầu.
 * Phụ trách: A (sửa giao diện, thêm băm mật khẩu ở phần nâng cao).
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("currentUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = WebUtil.trim(req.getParameter("username"));
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");
        String next = req.getParameter("next");

        if (username.isEmpty() || password.isEmpty()) {
            showError(req, resp, "Nhập đủ tên đăng nhập và mật khẩu.");
            return;
        }

        User user;
        try {
            user = userDAO.findByLogin(username, password);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        if (user == null) {
            showError(req, resp, "Sai tên đăng nhập hoặc mật khẩu.");
            return;
        }

        user.setPassword(null);          // không giữ mật khẩu trong session
        HttpSession session = req.getSession();
        req.changeSessionId();           // đổi mã phiên sau khi đăng nhập cho an toàn
        session.setAttribute("currentUser", user);

        // Chỉ chuyển tới đường dẫn nội bộ của web (bắt đầu bằng 1 dấu /)
        boolean safeNext = next != null && next.startsWith("/") && !next.startsWith("//");
        resp.sendRedirect(req.getContextPath() + (safeNext ? next : "/home"));
    }

    private void showError(HttpServletRequest req, HttpServletResponse resp, String message)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}
