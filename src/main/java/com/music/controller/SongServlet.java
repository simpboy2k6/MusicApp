package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.CommentDAO;
import com.music.dao.FavoriteDAO;
import com.music.dao.SongDAO;
import com.music.model.Song;
import com.music.model.User;
import com.music.util.WebUtil;

/**
 * Phụ trách: Hào.
 * GET /songs        -> danh sách bài hát (song-list.jsp), dữ liệu: songs
 * GET /songs?id=5   -> chi tiết + nghe nhạc (song-detail.jsp), dữ liệu: song, comments, isFavorite
 *
 * comments lấy bằng CommentDAO.findBySong (của Khoa), isFavorite bằng FavoriteDAO.isFavorite (của Hoàng).
 * Khi hai hàm đó chưa viết xong, chúng trả về danh sách rỗng / false nên trang vẫn chạy bình thường.
 */
@WebServlet("/songs")
public class SongServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final SongDAO songDAO = new SongDAO();
    private final CommentDAO commentDAO = new CommentDAO();     // của Khoa
    private final FavoriteDAO favoriteDAO = new FavoriteDAO();  // của Hoàng

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            if (req.getParameter("id") == null) {
                req.setAttribute("songs", songDAO.findAll());
                req.getRequestDispatcher("/WEB-INF/views/song-list.jsp").forward(req, resp);
                return;
            }

            int id = WebUtil.parseInt(req.getParameter("id"), -1);
            Song song = songDAO.findById(id);
            if (song == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            User user = (User) req.getSession().getAttribute("currentUser");
            req.setAttribute("song", song);
            req.setAttribute("comments", commentDAO.findBySong(id));
            req.setAttribute("isFavorite", user != null && favoriteDAO.isFavorite(user.getId(), id));
            req.getRequestDispatcher("/WEB-INF/views/song-detail.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
