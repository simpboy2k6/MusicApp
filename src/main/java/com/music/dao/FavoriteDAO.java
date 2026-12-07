package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.music.model.Song;

public class FavoriteDAO {

    private final SongDAO songDAO = new SongDAO();

    public boolean isFavorite(int userId, int songId) throws SQLException {
        String sql = "SELECT 1 FROM favorites WHERE user_id = ? AND song_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, songId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void add(int userId, int songId) throws SQLException {
        String sql = "INSERT IGNORE INTO favorites (user_id, song_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, songId);
            ps.executeUpdate();
        }
    }

    public void remove(int userId, int songId) throws SQLException {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND song_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, songId);
            ps.executeUpdate();
        }
    }

    public List<Song> findSongsByUser(int userId) throws SQLException {
        return songDAO.findFavorites(userId);
    }
}