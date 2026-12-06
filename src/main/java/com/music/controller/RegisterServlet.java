package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: A.
 * GET  /register -> form đăng ký (register.jsp)
 * POST /register -> kiểm tra dữ liệu, tên đăng nhập chưa có thì UserDAO.insert, xong chuyển về /login
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (A): đọc username, password, nhập lại password, họ tên, email; kiểm tra; lưu.
        resp.sendRedirect(req.getContextPath() + "/register");
    }
}
