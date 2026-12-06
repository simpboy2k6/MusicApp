package com.music.model;

import java.sql.Timestamp;

/**
 * Một bài hát trong bảng songs.
 * artistName và genreName không có trong bảng songs: lấy bằng JOIN để hiển thị cho tiện.
 */
public class Song {
    private int id;
    private String title;
    private int artistId;
    private int genreId;
    private Integer releaseYear; // Integer vì cột này được phép để trống
    private String description;
    private String audioFile;    // tên file mp3 trong thư mục upload
    private String coverImage;   // tên file ảnh bìa trong thư mục upload
    private Timestamp createdAt;

    private String artistName;
    private String genreName;

    public Song() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getArtistId() { return artistId; }
    public void setArtistId(int artistId) { this.artistId = artistId; }

    public int getGenreId() { return genreId; }
    public void setGenreId(int genreId) { this.genreId = genreId; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAudioFile() { return audioFile; }
    public void setAudioFile(String audioFile) { this.audioFile = audioFile; }

    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getArtistName() { return artistName; }
    public void setArtistName(String artistName) { this.artistName = artistName; }

    public String getGenreName() { return genreName; }
    public void setGenreName(String genreName) { this.genreName = genreName; }
}
