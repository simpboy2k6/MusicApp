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
import com.music.model.Artist;
import com.music.util.UploadUtil;
import com.music.util.WebUtil;

@WebServlet("/admin/artists")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024, maxRequestSize = 15 * 1024 * 1024)
public class AdminArtistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String LIST_VIEW = "/WEB-INF/views/admin/artist-list.jsp";
    private static final String FORM_VIEW = "/WEB-INF/views/admin/artist-form.jsp";
    private static final int ER_ROW_IS_REFERENCED = 1451;

    private final ArtistDAO artistDAO = new ArtistDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                req.getRequestDispatcher(FORM_VIEW).forward(req, resp);

            } else if ("edit".equals(action)) {
                Artist artist = artistDAO.findById(WebUtil.parseInt(req.getParameter("id"), -1));
                if (artist == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                req.setAttribute("artist", artist);
                req.getRequestDispatcher(FORM_VIEW).forward(req, resp);

            } else {
                req.setAttribute("artists", artistDAO.findAll());
                req.getRequestDispatcher(LIST_VIEW).forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String contentType = req.getContentType();
        if (contentType != null && contentType.toLowerCase().startsWith("multipart/")) {
            try {
                req.getParts();
            } catch (IllegalStateException e) {
                req.getSession().setAttribute("flashError", "File quá lớn: ảnh tối đa 10 MB.");
                resp.sendRedirect(req.getContextPath() + "/admin/artists");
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
            Artist old = null;
            if (editing) {
                old = artistDAO.findById(id);
                if (old == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
            }

            Artist artist = new Artist();
            artist.setId(id);
            artist.setName(WebUtil.trim(req.getParameter("name")));
            artist.setCountry(WebUtil.trim(req.getParameter("country")));
            artist.setBio(WebUtil.trim(req.getParameter("bio")));
            artist.setImage(old == null ? null : old.getImage());

            if (artist.getName().isEmpty()) {
                showForm(req, resp, artist, "Tên ca sĩ không được để trống.");
                return;
            }
            if (artist.getName().length() > 100) {
                showForm(req, resp, artist, "Tên ca sĩ tối đa 100 ký tự.");
                return;
            }
            if (artist.getCountry().length() > 50) {
                showForm(req, resp, artist, "Quốc gia tối đa 50 ký tự.");
                return;
            }

            String newImage;
            try {
                newImage = UploadUtil.save(req.getPart("image"), UploadUtil.IMAGE_TYPES);
            } catch (IllegalArgumentException e) {
                showForm(req, resp, artist, e.getMessage());
                return;
            }
            if (newImage != null) {
                artist.setImage(newImage);
            }

            try {
                if (editing) {
                    artistDAO.update(artist);
                } else {
                    artistDAO.insert(artist);
                }
            } catch (SQLException e) {
                UploadUtil.delete(newImage);
                throw e;
            }

            if (editing) {
                if (newImage != null) {
                    UploadUtil.delete(old.getImage());
                }
                req.getSession().setAttribute("flash", "Đã sửa ca sĩ \"" + artist.getName() + "\".");
            } else {
                req.getSession().setAttribute("flash", "Đã thêm ca sĩ \"" + artist.getName() + "\".");
            }
            resp.sendRedirect(req.getContextPath() + "/admin/artists");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp, int id)
            throws SQLException, IOException {
        try {
            Artist old = artistDAO.findById(id);
            if (old != null && artistDAO.delete(id)) {
                UploadUtil.delete(old.getImage());
                req.getSession().setAttribute("flash", "Đã xóa ca sĩ \"" + old.getName() + "\".");
            } else {
                req.getSession().setAttribute("flashError", "Không tìm thấy ca sĩ cần xóa.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == ER_ROW_IS_REFERENCED) {
                req.getSession().setAttribute("flashError",
                        "Không xóa được: ca sĩ này đang có bài hát. Hãy xóa các bài hát của ca sĩ này trước.");
            } else {
                throw e;
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/artists");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Artist artist, String error)
            throws ServletException, IOException {
        req.setAttribute("artist", artist);
        req.setAttribute("error", error);
        req.getRequestDispatcher(FORM_VIEW).forward(req, resp);
    }
}