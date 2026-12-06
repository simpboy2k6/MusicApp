package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: B.
 * GET /songs        -> danh sách bài hát (song-list.jsp), dữ liệu: songs
 * GET /songs?id=5   -> chi tiết + nghe nhạc (song-detail.jsp), dữ liệu: song
 *                      (A thêm comments, C thêm isFavorite khi làm phần của mình)
 */
@WebServlet("/songs")
public class SongServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (B): dùng SongDAO.findAll / findById rồi req.setAttribute(...)
        if (req.getParameter("id") != null) {
            req.getRequestDispatcher("/WEB-INF/views/song-detail.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/song-list.jsp").forward(req, resp);
        }
    }
}
