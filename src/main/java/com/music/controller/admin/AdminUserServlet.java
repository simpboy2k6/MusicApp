package com.music.controller.admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: A.
 * GET  /admin/users                        -> danh sách tài khoản (user-list.jsp)
 * POST /admin/users action=role,   id, role -> đổi quyền USER/ADMIN
 * POST /admin/users action=delete, id       -> xóa tài khoản (không cho admin tự xóa chính mình)
 */
@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (A): UserDAO.findAll
        req.getRequestDispatcher("/WEB-INF/views/admin/user-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (A)
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }
}
