package com.music.model;

import java.sql.Timestamp;

/** Một tài khoản trong bảng users. Quyền là "USER" hoặc "ADMIN". */
public class User {
    public static final String ROLE_USER = "USER";
    public static final String ROLE_ADMIN = "ADMIN";

    private int id;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String role;
    private Timestamp createdAt;

    public User() {
    }

    public boolean isAdmin() {
        return ROLE_ADMIN.equals(role);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
