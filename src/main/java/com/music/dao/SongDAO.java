package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Song;

/**
 * Phụ trách: B (riêng hàm search: C).
 * findLatest đã viết xong để trang chủ chạy được; các hàm còn lại viết theo mẫu GenreDAO.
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
        List<Song> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    // TODO (B): danh sách tất cả bài hát, mới nhất trước
    public List<Song> findAll() throws SQLException {
        return new ArrayList<>();
    }

    // TODO (B): một bài hát theo id, không có thì trả về null
    public Song findById(int id) throws SQLException {
        return null;
    }

    // TODO (C): các bài hát của một ca sĩ, dùng cho trang chi tiết ca sĩ
    public List<Song> findByArtist(int artistId) throws SQLException {
        return new ArrayList<>();
    }

    // TODO (B): thêm bài hát
    public void insert(Song song) throws SQLException {
    }

    // TODO (B): sửa bài hát
    public boolean update(Song song) throws SQLException {
        return false;
    }

    // TODO (B): xóa bài hát (yêu thích và bình luận của bài tự xóa theo nhờ ON DELETE CASCADE)
    public boolean delete(int id) throws SQLException {
        return false;
    }

    /**
     * TODO (C): tìm theo từ khóa (trong tên bài hoặc tên ca sĩ) và thể loại.
     * genreId = 0 nghĩa là mọi thể loại. Gợi ý SQL:
     *   SELECT_WITH_NAMES + "WHERE (s.title LIKE ? OR a.name LIKE ?) AND (? = 0 OR s.genre_id = ?) ORDER BY s.created_at DESC"
     *   tham số 1 và 2: "%" + keyword + "%"; tham số 3 và 4: genreId
     */
    public List<Song> search(String keyword, int genreId) throws SQLException {
        return new ArrayList<>();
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
