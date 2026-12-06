package com.music.controller.admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: C. Làm theo đúng mẫu AdminGenreServlet (danh sách + form thêm/sửa + xóa).
 * Xóa ca sĩ còn bài hát sẽ bị lỗi SQL mã 1451: bắt lỗi và báo bằng flashError như mẫu.
 */
@WebServlet("/admin/artists")
public class AdminArtistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C): action add / edit -> artist-form.jsp; mặc định -> artist-list.jsp
        req.getRequestDispatcher("/WEB-INF/views/admin/artist-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C): action add / edit / delete
        resp.sendRedirect(req.getContextPath() + "/admin/artists");
    }
}
