package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: A. Nằm dưới /user/* nên AuthFilter đã chặn sẵn khi chưa đăng nhập.
 * GET  /user/profile                    -> trang hồ sơ (profile.jsp)
 * POST /user/profile action=update      -> sửa họ tên, email (nhớ cập nhật lại currentUser trong session)
 * POST /user/profile action=password    -> đổi mật khẩu (kiểm tra mật khẩu cũ trước)
 */
@WebServlet("/user/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (A)
        resp.sendRedirect(req.getContextPath() + "/user/profile");
    }
}
