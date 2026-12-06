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
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    // TODO (A): kiểm tra tên đăng nhập đã có chưa (dùng khi đăng ký)
    public boolean existsUsername(String username) throws SQLException {
        return false;
    }

    // TODO (A): thêm tài khoản mới với quyền USER (đăng ký)
    public void insert(User user) throws SQLException {
    }

    // TODO (A): lấy tài khoản theo id
    public User findById(int id) throws SQLException {
        return null;
    }

    // TODO (A): sửa họ tên, email (trang hồ sơ)
    public boolean updateProfile(User user) throws SQLException {
        return false;
    }

    // TODO (A): đổi mật khẩu
    public boolean updatePassword(int userId, String newPassword) throws SQLException {
        return false;
    }

    // TODO (A): danh sách tài khoản cho admin
    public List<User> findAll() throws SQLException {
        return new ArrayList<>();
    }

    // TODO (A): admin đổi quyền USER/ADMIN
    public boolean updateRole(int userId, String role) throws SQLException {
        return false;
    }

    // TODO (A): admin xóa tài khoản (không cho tự xóa chính mình)
    public boolean delete(int userId) throws SQLException {
        return false;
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
