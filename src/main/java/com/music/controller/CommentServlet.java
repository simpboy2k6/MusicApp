package com.music.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Phụ trách: A. Chỉ nhận POST, xong thì quay lại trang chi tiết bài hát.
 * POST /user/comments action=add,    songId, content
 * POST /user/comments action=edit,   id, content   (chỉ người viết được sửa)
 * POST /user/comments action=delete, id            (người viết hoặc admin được xóa)
 * Hiển thị bình luận: common/comment-box.jsp (B nhúng vào song-detail.jsp).
 */
@WebServlet("/user/comments")
public class CommentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // TODO (A)
        String songId = req.getParameter("songId");
        resp.sendRedirect(req.getContextPath() + "/songs" + (songId == null ? "" : "?id=" + songId));
    }
}
