package com.music.controller.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.ArtistDAO;
import com.music.dao.GenreDAO;
import com.music.dao.SongDAO;
import com.music.model.Song;
import com.music.util.UploadUtil;
import com.music.util.WebUtil;

/**
 * Phụ trách: Hào. Cùng cách làm với AdminGenreServlet, thêm phần upload file nhạc và ảnh bìa.
 *
 * GET  /admin/songs                       -> danh sách (admin/song-list.jsp)
 * GET  /admin/songs?action=add            -> form thêm (admin/song-form.jsp)
 * GET  /admin/songs?action=edit&id=3      -> form sửa
 * POST /admin/songs  action=add|edit      -> lưu (form multipart: ô chữ + file "audio", "cover")
 * POST /admin/songs  action=delete, id    -> xóa bài hát và file của nó
 *
 * File upload lưu trong AppConfig.UPLOAD_DIR; CSDL chỉ lưu tên file (cột audio_file, cover_image).
 */
@WebServlet("/admin/songs")
@MultipartConfig(maxFileSize = 20 * 1024 * 1024, maxRequestSize = 25 * 1024 * 1024)
public class AdminSongServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String LIST_VIEW = "/WEB-INF/views/admin/song-list.jsp";
    private static final String FORM_VIEW = "/WEB-INF/views/admin/song-form.jsp";

    /** Mã lỗi MySQL: ca sĩ hoặc thể loại được chọn không còn trong CSDL (khóa ngoại). */
    private static final int ER_NO_REFERENCED_ROW = 1452;

    private final SongDAO songDAO = new SongDAO();
    private final ArtistDAO artistDAO = new ArtistDAO();   // của Hoàng: cần findAll cho ô chọn ca sĩ
    private final GenreDAO genreDAO = new GenreDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                showForm(req, resp, null, null);
            } else if ("edit".equals(action)) {
                Song song = songDAO.findById(WebUtil.parseInt(req.getParameter("id"), -1));
                if (song == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                showForm(req, resp, song, null);
            } else {
                req.setAttribute("songs", songDAO.findAll());
                req.getRequestDispatcher(LIST_VIEW).forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Form có file mà file vượt giới hạn thì Tomcat không đọc được form: báo lỗi ngay
        String contentType = req.getContentType();
        if (contentType != null && contentType.toLowerCase().startsWith("multipart/")) {
            try {
                req.getParts();
            } catch (IllegalStateException e) {
                req.getSession().setAttribute("flashError", "File quá lớn: nhạc tối đa 20 MB.");
                resp.sendRedirect(req.getContextPath() + "/admin/songs");
                return;
            }
        }

        String action = req.getParameter("action");
        int id = WebUtil.parseInt(req.getParameter("id"), -1);
        try {
            if ("delete".equals(action)) {
                delete(req, resp, id);
                return;
            }

            boolean editing = "edit".equals(action);
            Song old = null;
            if (editing) {
                old = songDAO.findById(id);
                if (old == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
            }

            // 1. Đọc dữ liệu chữ từ form
            Song song = new Song();
            song.setId(id);
            song.setTitle(WebUtil.trim(req.getParameter("title")));
            song.setArtistId(WebUtil.parseInt(req.getParameter("artistId"), 0));
            song.setGenreId(WebUtil.parseInt(req.getParameter("genreId"), 0));
            song.setDescription(WebUtil.trim(req.getParameter("description")));
            String yearText = WebUtil.trim(req.getParameter("releaseYear"));
            song.setReleaseYear(yearText.isEmpty() ? null : WebUtil.parseInt(yearText, -1));
            song.setAudioFile(old == null ? null : old.getAudioFile());
            song.setCoverImage(old == null ? null : old.getCoverImage());

            // 2. Kiểm tra
            String error = validate(song);
            if (error != null) {
                showForm(req, resp, song, error);
                return;
            }

            // 3. Lưu file (nếu có chọn file mới)
            String newAudio;
            String newCover;
            try {
                newAudio = UploadUtil.save(req.getPart("audio"), UploadUtil.AUDIO_TYPES);
                newCover = UploadUtil.save(req.getPart("cover"), UploadUtil.IMAGE_TYPES);
            } catch (IllegalArgumentException e) {
                showForm(req, resp, song, e.getMessage());
                return;
            }
            if (newAudio != null) {
                song.setAudioFile(newAudio);
            }
            if (newCover != null) {
                song.setCoverImage(newCover);
            }

            // 4. Ghi CSDL. Lỗi thì xóa file vừa lưu để thư mục upload không bị rác.
            try {
                if (editing) {
                    songDAO.update(song);
                } else {
                    songDAO.insert(song);
                }
            } catch (SQLException e) {
                UploadUtil.delete(newAudio);
                UploadUtil.delete(newCover);
                if (e.getErrorCode() == ER_NO_REFERENCED_ROW) {
                    showForm(req, resp, song, "Ca sĩ hoặc thể loại đã chọn không còn tồn tại. Hãy chọn lại.");
                    return;
                }
                throw e;
            }

            if (editing) {
                // Đã lưu tên file mới vào CSDL thì mới xóa file cũ
                if (newAudio != null) {
                    UploadUtil.delete(old.getAudioFile());
                }
                if (newCover != null) {
                    UploadUtil.delete(old.getCoverImage());
                }
                req.getSession().setAttribute("flash", "Đã sửa bài hát \"" + song.getTitle() + "\".");
            } else {
                req.getSession().setAttribute("flash", "Đã thêm bài hát \"" + song.getTitle() + "\".");
            }
            resp.sendRedirect(req.getContextPath() + "/admin/songs");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    /** Xóa bài hát rồi xóa luôn file nhạc và ảnh bìa của nó. */
    private void delete(HttpServletRequest req, HttpServletResponse resp, int id)
            throws SQLException, IOException {
        Song old = songDAO.findById(id);
        if (old != null && songDAO.delete(id)) {
            UploadUtil.delete(old.getAudioFile());
            UploadUtil.delete(old.getCoverImage());
            req.getSession().setAttribute("flash", "Đã xóa bài hát \"" + old.getTitle() + "\".");
        } else {
            req.getSession().setAttribute("flashError", "Không tìm thấy bài hát cần xóa.");
        }
        resp.sendRedirect(req.getContextPath() + "/admin/songs");
    }

    private String validate(Song song) {
        if (song.getTitle().isEmpty()) {
            return "Tên bài hát không được để trống.";
        }
        if (song.getTitle().length() > 150) {
            return "Tên bài hát tối đa 150 ký tự.";
        }
        if (song.getArtistId() <= 0) {
            return "Hãy chọn ca sĩ.";
        }
        if (song.getGenreId() <= 0) {
            return "Hãy chọn thể loại.";
        }
        Integer year = song.getReleaseYear();
        if (year != null && (year < 1900 || year > 2100)) {
            return "Năm phát hành không hợp lệ.";
        }
        return null;
    }

    /** Hiện form (thêm/sửa/lỗi). Form cần thêm danh sách ca sĩ và thể loại cho 2 ô chọn. */
    private void showForm(HttpServletRequest req, HttpServletResponse resp, Song song, String error)
            throws ServletException, IOException {
        try {
            req.setAttribute("artists", artistDAO.findAll());
            req.setAttribute("genres", genreDAO.findAll());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.setAttribute("song", song);
        req.setAttribute("error", error);
        req.getRequestDispatcher(FORM_VIEW).forward(req, resp);
    }
}
