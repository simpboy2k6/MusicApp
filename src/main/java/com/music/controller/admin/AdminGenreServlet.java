package com.music.controller.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.GenreDAO;
import com.music.model.Genre;
import com.music.util.WebUtil;

/**
 * ===== SERVLET MẪU: thêm / sửa / xóa đầy đủ. B và C copy cách làm này cho bài hát, ca sĩ. =====
 *
 * GET  /admin/genres                     -> danh sách (genre-list.jsp)
 * GET  /admin/genres?action=add          -> form thêm (genre-form.jsp)
 * GET  /admin/genres?action=edit&id=3    -> form sửa (genre-form.jsp)
 * POST /admin/genres  action=add         -> lưu mới
 * POST /admin/genres  action=edit, id    -> lưu sửa
 * POST /admin/genres  action=delete, id  -> xóa
 *
 * Sau mỗi lần lưu/xóa thành công: đặt thông báo vào session rồi redirect về danh sách
 * (mẫu Post/Redirect/Get, bấm F5 không bị lưu trùng).
 */
@WebServlet("/admin/genres")
public class AdminGenreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String LIST_VIEW = "/WEB-INF/views/admin/genre-list.jsp";
    private static final String FORM_VIEW = "/WEB-INF/views/admin/genre-form.jsp";

    /** Mã lỗi MySQL: trùng giá trị UNIQUE và vướng khóa ngoại khi xóa. */
    private static final int ER_DUP_ENTRY = 1062;
    private static final int ER_ROW_IS_REFERENCED = 1451;

    private final GenreDAO genreDAO = new GenreDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                req.getRequestDispatcher(FORM_VIEW).forward(req, resp);

            } else if ("edit".equals(action)) {
                Genre genre = genreDAO.findById(WebUtil.parseInt(req.getParameter("id"), -1));
                if (genre == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                req.setAttribute("genre", genre);
                req.getRequestDispatcher(FORM_VIEW).forward(req, resp);

            } else {
                req.setAttribute("genres", genreDAO.findAll());
                req.getRequestDispatcher(LIST_VIEW).forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        int id = WebUtil.parseInt(req.getParameter("id"), -1);

        if ("delete".equals(action)) {
            delete(req, resp, id);
            return;
        }

        // Thêm và sửa dùng chung một form
        Genre genre = new Genre(id, WebUtil.trim(req.getParameter("name")));
        if (genre.getName().isEmpty()) {
            showForm(req, resp, genre, "Tên thể loại không được để trống.");
            return;
        }
        if (genre.getName().length() > 50) {
            showForm(req, resp, genre, "Tên thể loại tối đa 50 ký tự.");
            return;
        }

        try {
            if ("edit".equals(action)) {
                if (!genreDAO.update(genre)) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                req.getSession().setAttribute("flash", "Đã sửa thể loại \"" + genre.getName() + "\".");
            } else {
                genreDAO.insert(genre);
                req.getSession().setAttribute("flash", "Đã thêm thể loại \"" + genre.getName() + "\".");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == ER_DUP_ENTRY) {
                showForm(req, resp, genre, "Thể loại \"" + genre.getName() + "\" đã có rồi.");
                return;
            }
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/genres");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp, int id)
            throws ServletException, IOException {
        try {
            if (genreDAO.delete(id)) {
                req.getSession().setAttribute("flash", "Đã xóa thể loại.");
            } else {
                req.getSession().setAttribute("flashError", "Không tìm thấy thể loại cần xóa.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == ER_ROW_IS_REFERENCED) {
                req.getSession().setAttribute("flashError",
                        "Không xóa được: thể loại này đang có bài hát. Hãy đổi thể loại của các bài đó trước.");
            } else {
                throw new ServletException(e);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/genres");
    }

    /** Hiện lại form kèm lỗi, giữ nguyên dữ liệu người dùng vừa nhập. */
    private void showForm(HttpServletRequest req, HttpServletResponse resp, Genre genre, String error)
            throws ServletException, IOException {
        req.setAttribute("genre", genre);
        req.setAttribute("error", error);
        req.getRequestDispatcher(FORM_VIEW).forward(req, resp);
    }
}
