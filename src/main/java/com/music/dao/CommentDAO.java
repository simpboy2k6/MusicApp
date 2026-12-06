package com.music.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Comment;

/**
 * Phụ trách: A.
 * Bảng comments: id, user_id, song_id, content, created_at.
 */
public class CommentDAO {

    // TODO (A): bình luận của một bài hát, mới nhất trước, kèm username (JOIN users)
    public List<Comment> findBySong(int songId) throws SQLException {
        return new ArrayList<>();
    }

    // TODO (A): lấy một bình luận theo id (để kiểm tra ai là người viết trước khi sửa/xóa)
    public Comment findById(int id) throws SQLException {
        return null;
    }

    // TODO (A): thêm bình luận
    public void insert(Comment comment) throws SQLException {
    }

    // TODO (A): sửa nội dung bình luận
    public boolean updateContent(int id, String content) throws SQLException {
        return false;
    }

    // TODO (A): xóa bình luận
    public boolean delete(int id) throws SQLException {
        return false;
    }
}
