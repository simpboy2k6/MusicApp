package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: C.
 * GET /search?q=...&genre=3 -> trang tìm kiếm (search.jsp)
 * Dữ liệu gửi sang JSP: genres (cho ô chọn thể loại), songs (kết quả), q và genre (để giữ lại giá trị đã nhập).
 * Chưa nhập gì thì chỉ hiện form, chưa tìm.
 */
@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C): GenreDAO.findAll cho ô chọn; SongDAO.search(q, genreId) khi có từ khóa hoặc thể loại
        req.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(req, resp);
    }
}
