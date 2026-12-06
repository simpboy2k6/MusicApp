package com.music.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Artist;

/**
 * Phụ trách: C.
 * Viết theo mẫu GenreDAO. Bảng artists: id, name, country, bio, image.
 */
public class ArtistDAO {

    // TODO (C): danh sách ca sĩ, sắp theo tên
    public List<Artist> findAll() throws SQLException {
        return new ArrayList<>();
    }

    // TODO (C): một ca sĩ theo id, không có thì trả về null
    public Artist findById(int id) throws SQLException {
        return null;
    }

    // TODO (C): thêm ca sĩ
    public void insert(Artist artist) throws SQLException {
    }

    // TODO (C): sửa ca sĩ
    public boolean update(Artist artist) throws SQLException {
        return false;
    }

    // TODO (C): xóa ca sĩ. Ca sĩ còn bài hát thì MySQL chặn (mã lỗi 1451), Servlet báo cho người dùng.
    public boolean delete(int id) throws SQLException {
        return false;
    }
}
