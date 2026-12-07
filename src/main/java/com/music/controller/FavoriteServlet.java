package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.FavoriteDAO;
import com.music.model.User;
import com.music.util.WebUtil;

@WebServlet("/user/favorites")
public class FavoriteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final FavoriteDAO favoriteDAO = new FavoriteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        try {
            req.setAttribute("songs", favoriteDAO.findSongsByUser(currentUser.getId()));
            req.getRequestDispatcher("/WEB-INF/views/favorites.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        String action = req.getParameter("action");
        int songId = WebUtil.parseInt(req.getParameter("songId"), -1);
        String redirect = req.getParameter("redirect");

        try {
            if (songId > 0) {
                if ("add".equals(action)) {
                    favoriteDAO.add(currentUser.getId(), songId);
                    req.getSession().setAttribute("flash", "Đã thêm vào danh sách yêu thích.");
                } else if ("remove".equals(action)) {
                    favoriteDAO.remove(currentUser.getId(), songId);
                    req.getSession().setAttribute("flash", "Đã bỏ khỏi danh sách yêu thích.");
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        if ("detail".equals(redirect) && songId > 0) {
            resp.sendRedirect(req.getContextPath() + "/songs?id=" + songId);
        } else {
            resp.sendRedirect(req.getContextPath() + "/user/favorites");
        }
    }
}