package com.music.model;

/** Một ca sĩ trong bảng artists. */
public class Artist {
    private int id;
    private String name;
    private String country;
    private String bio;
    private String image; // chỉ lưu tên file ảnh, file thật nằm trong thư mục upload

    public Artist() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
