package com.music.controller.admin;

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
 * Phụ trách: Khoa.
 * GET  /admin/users                        -> danh sách tài khoản (admin/user-list.jsp)
 * POST /admin/users action=role,   id, role -> đổi quyền USER/ADMIN
 * POST /admin/users action=delete, id       -> xóa tài khoản
 * Admin không được tự đổi quyền hay tự xóa chính mình (tránh mất hết quyền quản trị).
 */
@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("users", userDAO.findAll());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/admin/user-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User me = (User) session.getAttribute("currentUser");
        String action = req.getParameter("action");
        int id = WebUtil.parseInt(req.getParameter("id"), -1);

        try {
            if (id == me.getId()) {
                session.setAttribute("flashError", "Không thể tự đổi quyền hoặc tự xóa tài khoản đang đăng nhập.");
            } else if ("role".equals(action)) {
                String role = req.getParameter("role");
                if (!User.ROLE_USER.equals(role) && !User.ROLE_ADMIN.equals(role)) {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }
                if (userDAO.updateRole(id, role)) {
                    session.setAttribute("flash", "Đã đổi quyền thành " + role + ".");
                }
            } else if ("delete".equals(action)) {
                if (userDAO.delete(id)) {
                    session.setAttribute("flash", "Đã xóa tài khoản.");
                } else {
                    session.setAttribute("flashError", "Không tìm thấy tài khoản cần xóa.");
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }
}