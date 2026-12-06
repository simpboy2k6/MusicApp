package com.music.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Song;

/**
 * Phụ trách: C.
 * Bảng favorites: (user_id, song_id) là khóa chính nên một user không thích trùng một bài.
 */
public class FavoriteDAO {

    // TODO (C): user đã thích bài này chưa (để hiện nút "Thích" hay "Bỏ thích")
    public boolean isFavorite(int userId, int songId) throws SQLException {
        return false;
    }

    // TODO (C): thêm vào yêu thích. Gợi ý: INSERT IGNORE INTO favorites (user_id, song_id) VALUES (?, ?)
    public void add(int userId, int songId) throws SQLException {
    }

    // TODO (C): bỏ yêu thích
    public void remove(int userId, int songId) throws SQLException {
    }

    // TODO (C): danh sách bài hát yêu thích của một user (JOIN songs, artists, genres)
    public List<Song> findSongsByUser(int userId) throws SQLException {
        return new ArrayList<>();
    }
}
