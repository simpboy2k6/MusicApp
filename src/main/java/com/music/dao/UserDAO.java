package com.music.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.music.model.User;

/**
 * Phụ trách: A.
 * findByLogin đã viết xong để đăng nhập chạy được ngay; các hàm còn lại viết theo mẫu GenreDAO.
 */
public class UserDAO {

    /** Đúng tên đăng nhập và mật khẩu thì trả về User, sai thì trả về null. */
    public User findByLogin(String username, String password) throws SQLException {
        // Bản cơ bản so mật khẩu dạng thường. Phần nâng cao: băm SHA-256 rồi mới so.
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    // TODO (A): kiểm tra tên đăng nhập đã có chưa (dùng khi đăng ký)
    public boolean existsUsername(String username) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE username = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
        return false;
    }

    // TODO (A): thêm tài khoản mới với quyền USER (đăng ký)
    public void insert(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password, full_name, email, role) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFullName());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getRole() == null ? User.ROLE_USER : user.getRole());
            ps.executeUpdate();
        }
    }

    // TODO (A): lấy tài khoản theo id
    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?"
        try(Connection conn = DBConnection.getConnection();PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next())return map(rs);
                else return null;
            }
        }
        return null;
    }

    // TODO (A): sửa họ tên, email (trang hồ sơ)
    public boolean updateProfile(User user) throws SQLException {
        String sql = "UPDATE users SET full_name = ?, email = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setInt(3, user.getId());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean checkPassword(int userId, String password) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE id = ? AND password = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
    // TODO (A): đổi mật khẩu
    public boolean updatePassword(int userId, String newPassword) throws SQLException {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }

    // TODO (A): danh sách tài khoản cho admin
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY id";
        List<User> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = map(rs);
                u.setPassword(null);   // trang admin không cần mật khẩu
                list.add(u);
            }
        }
        return list;
    }

    // TODO (A): admin đổi quyền USER/ADMIN
    public boolean updateRole(int userId, String role) throws SQLException {
        String sql = "UPDATE users SET role = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, role);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        }
    }

    // TODO (A): admin xóa tài khoản (không cho tự xóa chính mình)
    public boolean delete(int userId) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection con = DBConnection.getConnection();PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        }
    }

    private User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setFullName(rs.getString("full_name"));
        u.setEmail(rs.getString("email"));
        u.setRole(rs.getString("role"));
        u.setCreatedAt(rs.getTimestamp("created_at"));
        return u;
    }
}
