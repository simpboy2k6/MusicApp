package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.ArtistDAO;
import com.music.dao.SongDAO;
import com.music.model.Artist;
import com.music.util.WebUtil;

@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ArtistDAO artistDAO = new ArtistDAO();
    private final SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("id");
        try {
            if (idParam != null) {
                int id = WebUtil.parseInt(idParam, -1);
                Artist artist = artistDAO.findById(id);
                if (artist == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                req.setAttribute("artist", artist);
                req.setAttribute("songs", songDAO.findByArtist(id));
                req.getRequestDispatcher("/WEB-INF/views/artist-detail.jsp").forward(req, resp);
            } else {
                req.setAttribute("artists", artistDAO.findAll());
                req.getRequestDispatcher("/WEB-INF/views/artist-list.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}