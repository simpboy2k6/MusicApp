package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.SongDAO;
import com.music.util.AppConfig;

/**
 * Trang chủ. Đã chạy được: lấy các bài mới nhất từ CSDL rồi chuyển sang home.jsp.
 * B phụ trách làm đẹp thêm (bài theo thể loại, bài nghe nhiều...).
 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("songs", songDAO.findLatest(AppConfig.HOME_SONG_LIMIT));
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
