package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Song;

/**
 * Phụ trách: Hào (riêng findByArtist, search, findFavorites: Hoàng).
 * Viết theo mẫu GenreDAO: mỗi hàm tự mở/đóng kết nối, luôn dùng PreparedStatement.
 */
public class SongDAO {

    /** Phần SELECT dùng chung: lấy kèm tên ca sĩ và tên thể loại. */
    private static final String SELECT_WITH_NAMES =
            "SELECT s.*, a.name AS artist_name, g.name AS genre_name "
          + "FROM songs s "
          + "JOIN artists a ON s.artist_id = a.id "
          + "JOIN genres g ON s.genre_id = g.id ";

    /** Các bài mới thêm gần nhất, dùng cho trang chủ. */
    public List<Song> findLatest(int limit) throws SQLException {
        String sql = SELECT_WITH_NAMES + "ORDER BY s.created_at DESC, s.id DESC LIMIT ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit);
            return queryList(ps);
        }
    }

    /** Tất cả bài hát, mới nhất trước. */
    public List<Song> findAll() throws SQLException {
        String sql = SELECT_WITH_NAMES + "ORDER BY s.created_at DESC, s.id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return queryList(ps);
        }
    }

    /** Trả về null nếu không có bài hát với id này. */
    public Song findById(int id) throws SQLException {
        String sql = SELECT_WITH_NAMES + "WHERE s.id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            List<Song> list = queryList(ps);
            return list.isEmpty() ? null : list.get(0);
        }
    }

    /** (Hoàng) Các bài hát của một ca sĩ, dùng cho trang chi tiết ca sĩ. */
    public List<Song> findByArtist(int artistId) throws SQLException {
        String sql = SELECT_WITH_NAMES + "WHERE s.artist_id = ? ORDER BY s.release_year DESC, s.title";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, artistId);
            return queryList(ps);
        }
    }

    /**
     * (Hoàng) Tìm theo từ khóa (trong tên bài hoặc tên ca sĩ) và thể loại.
     * keyword rỗng = không lọc theo chữ; genreId = 0 = mọi thể loại.
     */
    public List<Song> search(String keyword, int genreId) throws SQLException {
        String sql = SELECT_WITH_NAMES
                + "WHERE (s.title LIKE ? OR a.name LIKE ?) AND (? = 0 OR s.genre_id = ?) "
                + "ORDER BY s.created_at DESC, s.id DESC";
        String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setInt(3, genreId);
            ps.setInt(4, genreId);
            return queryList(ps);
        }
    }

    /** (Hoàng) Các bài hát một user đã thích, thích gần nhất xếp trước. */
    public List<Song> findFavorites(int userId) throws SQLException {
        String sql = SELECT_WITH_NAMES
                + "JOIN favorites f ON f.song_id = s.id "
                + "WHERE f.user_id = ? ORDER BY f.created_at DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return queryList(ps);
        }
    }

    public void insert(Song song) throws SQLException {
        String sql = "INSERT INTO songs (title, artist_id, genre_id, release_year, description, audio_file, cover_image) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            fillParams(ps, song);
            ps.executeUpdate();
        }
    }

    /** Trả về true nếu có dòng được cập nhật. */
    public boolean update(Song song) throws SQLException {
        String sql = "UPDATE songs SET title = ?, artist_id = ?, genre_id = ?, release_year = ?, description = ?, "
                   + "audio_file = ?, cover_image = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            fillParams(ps, song);
            ps.setInt(8, song.getId());
            return ps.executeUpdate() > 0;
        }
    }

    /** Yêu thích và bình luận của bài tự xóa theo nhờ ON DELETE CASCADE. */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM songs WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    /** Gán 7 tham số đầu cho INSERT và UPDATE (cùng thứ tự cột). */
    private void fillParams(PreparedStatement ps, Song song) throws SQLException {
        ps.setString(1, song.getTitle());
        ps.setInt(2, song.getArtistId());
        ps.setInt(3, song.getGenreId());
        if (song.getReleaseYear() == null) {
            ps.setNull(4, Types.INTEGER);
        } else {
            ps.setInt(4, song.getReleaseYear());
        }
        ps.setString(5, song.getDescription());
        ps.setString(6, song.getAudioFile());
        ps.setString(7, song.getCoverImage());
    }

    private List<Song> queryList(PreparedStatement ps) throws SQLException {
        List<Song> list = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    private Song map(ResultSet rs) throws SQLException {
        Song s = new Song();
        s.setId(rs.getInt("id"));
        s.setTitle(rs.getString("title"));
        s.setArtistId(rs.getInt("artist_id"));
        s.setGenreId(rs.getInt("genre_id"));
        int year = rs.getInt("release_year");
        s.setReleaseYear(rs.wasNull() ? null : year);
        s.setDescription(rs.getString("description"));
        s.setAudioFile(rs.getString("audio_file"));
        s.setCoverImage(rs.getString("cover_image"));
        s.setCreatedAt(rs.getTimestamp("created_at"));
        s.setArtistName(rs.getString("artist_name"));
        s.setGenreName(rs.getString("genre_name"));
        return s;
    }
}
