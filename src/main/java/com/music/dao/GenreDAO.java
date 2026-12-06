package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.Genre;

/**
 * ===== DAO MẪU: cả nhóm làm theo cách viết của file này =====
 * - Mỗi hàm tự mở và tự đóng kết nối bằng try-with-resources.
 * - Luôn dùng PreparedStatement với dấu ?, không nối chuỗi SQL với dữ liệu người dùng nhập.
 * - Ném SQLException ra ngoài để Servlet quyết định báo lỗi gì cho người dùng.
 */
public class GenreDAO {

    public List<Genre> findAll() throws SQLException {
        String sql = "SELECT id, name FROM genres ORDER BY name";
        List<Genre> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    /** Trả về null nếu không có thể loại với id này. */
    public Genre findById(int id) throws SQLException {
        String sql = "SELECT id, name FROM genres WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void insert(Genre genre) throws SQLException {
        String sql = "INSERT INTO genres (name) VALUES (?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, genre.getName());
            ps.executeUpdate();
        }
    }

    /** Trả về true nếu có dòng được cập nhật. */
    public boolean update(Genre genre) throws SQLException {
        String sql = "UPDATE genres SET name = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, genre.getName());
            ps.setInt(2, genre.getId());
            return ps.executeUpdate() > 0;
        }
    }

    /** Thể loại đang có bài hát thì MySQL chặn xóa (khóa ngoại) và ném SQLException mã 1451. */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM genres WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Genre map(ResultSet rs) throws SQLException {
        return new Genre(rs.getInt("id"), rs.getString("name"));
    }
}
