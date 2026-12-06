package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: C.
 * GET /artists        -> danh sách ca sĩ (artist-list.jsp), dữ liệu: artists
 * GET /artists?id=2   -> chi tiết ca sĩ + bài hát của ca sĩ (artist-detail.jsp), dữ liệu: artist, songs
 */
@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C): dùng ArtistDAO và SongDAO.findByArtist
        if (req.getParameter("id") != null) {
            req.getRequestDispatcher("/WEB-INF/views/artist-detail.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/artist-list.jsp").forward(req, resp);
        }
    }
}
