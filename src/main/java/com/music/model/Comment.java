package com.music.model;

import java.sql.Timestamp;

/** Một bình luận trong bảng comments. username lấy bằng JOIN để hiển thị. */
public class Comment {
    private int id;
    private int userId;
    private int songId;
    private String content;
    private Timestamp createdAt;

    private String username;

    public Comment() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getSongId() { return songId; }
    public void setSongId(int songId) { this.songId = songId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
