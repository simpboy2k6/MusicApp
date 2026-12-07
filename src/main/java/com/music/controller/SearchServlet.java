package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.GenreDAO;
import com.music.dao.SongDAO;
import com.music.util.WebUtil;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final GenreDAO genreDAO = new GenreDAO();
    private final SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String q = WebUtil.trim(req.getParameter("q"));
        int genreId = WebUtil.parseInt(req.getParameter("genre"), 0);
        boolean searched = req.getParameter("q") != null || req.getParameter("genre") != null;

        try {
            req.setAttribute("genres", genreDAO.findAll());
            req.setAttribute("q", q);
            req.setAttribute("genre", genreId);
            req.setAttribute("searched", searched);

            if (searched && (!q.isEmpty() || genreId > 0)) {
                req.setAttribute("songs", songDAO.search(q, genreId));
            }
            req.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}