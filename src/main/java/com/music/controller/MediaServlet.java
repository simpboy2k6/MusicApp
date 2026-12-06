package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: B (tuần 2, cùng lúc làm upload).
 * GET /media/ten-file.mp3 -> đọc file trong AppConfig.UPLOAD_DIR và trả về cho trình duyệt.
 * Gợi ý: lấy tên file bằng req.getPathInfo(); chặn tên có ".." để không đọc được file ngoài thư mục;
 * đặt content type bằng getServletContext().getMimeType(tenFile); chép file vào resp.getOutputStream()
 * bằng java.nio.file.Files.copy(path, out).
 */
@WebServlet("/media/*")
public class MediaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (B)
        resp.sendError(HttpServletResponse.SC_NOT_FOUND);
    }
}
