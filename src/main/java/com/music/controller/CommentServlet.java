package com.music.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.music.dao.CommentDAO;
import com.music.model.Comment;
import com.music.model.User;
import com.music.util.WebUtil;

/**
 * Phụ trách: Khoa. Chỉ nhận POST, xong thì quay lại trang chi tiết bài hát (#comments).
 * POST /user/comments action=add,    songId, content
 * POST /user/comments action=edit,   id, content   (chỉ người viết được sửa)
 * POST /user/comments action=delete, id            (người viết hoặc admin được xóa)
 */
@WebServlet("/user/comments")
public class CommentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final int MAX_LENGTH = 1000;

    private final CommentDAO commentDAO = new CommentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("currentUser");
        String action = req.getParameter("action");
        String content = WebUtil.trim(req.getParameter("content"));
        int songId = WebUtil.parseInt(req.getParameter("songId"), -1);

        try {
            if ("add".equals(action)) {
                if (songId <= 0) {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }
                String error = checkContent(content);
                if (error != null) {
                    session.setAttribute("flashError", error);
                } else {
                    Comment c = new Comment();
                    c.setUserId(user.getId());
                    c.setSongId(songId);
                    c.setContent(content);
                    commentDAO.insert(c);
                }

            } else if ("edit".equals(action) || "delete".equals(action)) {
                Comment c = commentDAO.findById(WebUtil.parseInt(req.getParameter("id"), -1));
                if (c == null) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                songId = c.getSongId();
                boolean isOwner = c.getUserId() == user.getId();

                if ("edit".equals(action)) {
                    if (!isOwner) {                                // chỉ người viết được sửa
                        resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                        return;
                    }
                    String error = checkContent(content);
                    if (error != null) {
                        session.setAttribute("flashError", error);
                    } else {
                        commentDAO.updateContent(c.getId(), content);
                        session.setAttribute("flash", "Đã sửa bình luận.");
                    }
                } else {
                    if (!isOwner && !user.isAdmin()) {             // người viết hoặc admin được xóa
                        resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                        return;
                    }
                    commentDAO.delete(c.getId());
                    session.setAttribute("flash", "Đã xóa bình luận.");
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/songs?id=" + songId + "#comments");
    }

    private String checkContent(String content) {
        if (content.isEmpty()) {
            return "Bình luận không được để trống.";
        }
        if (content.length() > MAX_LENGTH) {
            return "Bình luận tối đa " + MAX_LENGTH + " ký tự.";
        }
        return null;
    }
}