package com.music.dao;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Mở kết nối tới MySQL. Mọi DAO đều lấy kết nối ở đây.
 *
 * Cấu hình đọc từ src/main/resources/db.properties (copy từ db.properties.example).
 * Không có file đó thì dùng giá trị mặc định: localhost:3306/music_web, user root, mật khẩu rỗng.
 *
 * Cách dùng trong DAO (try-with-resources tự đóng kết nối):
 *   try (Connection con = DBConnection.getConnection();
 *        PreparedStatement ps = con.prepareStatement("SELECT ...")) { ... }
 */
public final class DBConnection {

    private static final Properties CONFIG = loadConfig();

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(
                    CONFIG.getProperty("db.url"),
                    CONFIG.getProperty("db.user"),
                    CONFIG.getProperty("db.password"));
        } catch (SQLException e) {
            throw new SQLException("Không kết nối được CSDL. Kiểm tra MySQL đã bật chưa và user/password trong db.properties. "
                    + "Lỗi gốc: " + e.getMessage(), e.getSQLState(), e.getErrorCode(), e);
        }
    }

    private static Properties loadConfig() {
        Properties p = new Properties();
        p.setProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        p.setProperty("db.url", "jdbc:mysql://localhost:3306/music_web?useUnicode=true&characterEncoding=UTF-8"
                + "&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh");
        p.setProperty("db.user", "root");
        p.setProperty("db.password", "");

        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                p.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Không đọc được file db.properties", e);
        }

        try {
            Class.forName(p.getProperty("db.driver"));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Không tìm thấy driver " + p.getProperty("db.driver")
                    + ". Kiểm tra thư viện mysql-connector-j đã có trong project chưa.", e);
        }
        return p;
    }
}
