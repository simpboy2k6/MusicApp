package com.music.controller.admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: B. Làm theo đúng mẫu AdminGenreServlet (danh sách + form thêm/sửa + xóa).
 * Form cần ô chọn ca sĩ (ArtistDAO.findAll) và ô chọn thể loại (GenreDAO.findAll).
 *
 * Upload (tuần 2): form phải có enctype="multipart/form-data"; lấy file bằng req.getPart("audio"),
 * lưu vào AppConfig.UPLOAD_DIR, chỉ ghi tên file vào cột audio_file / cover_image.
 * Lưu ý: với form multipart, req.getParameter(...) vẫn đọc được các ô chữ nhờ @MultipartConfig.
 */
@WebServlet("/admin/songs")
@MultipartConfig(maxFileSize = 20 * 1024 * 1024, maxRequestSize = 25 * 1024 * 1024)
public class AdminSongServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (B): action add / edit -> song-form.jsp; mặc định -> song-list.jsp
        req.getRequestDispatcher("/WEB-INF/views/admin/song-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (B): action add / edit / delete
        resp.sendRedirect(req.getContextPath() + "/admin/songs");
    }
}
