package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: C. Nằm dưới /user/* nên phải đăng nhập.
 * GET  /user/favorites                        -> danh sách bài yêu thích của mình (favorites.jsp)
 * POST /user/favorites action=add,    songId  -> thêm, xong quay lại trang bài hát
 * POST /user/favorites action=remove, songId  -> bỏ thích
 * Nút thích nằm trong common/favorite-button.jsp (B nhúng vào song-detail.jsp).
 */
@WebServlet("/user/favorites")
public class FavoriteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C): FavoriteDAO.findSongsByUser(currentUser.getId())
        req.getRequestDispatcher("/WEB-INF/views/favorites.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (C)
        resp.sendRedirect(req.getContextPath() + "/user/favorites");
    }
}
