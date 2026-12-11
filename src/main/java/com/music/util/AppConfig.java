package com.music.util;

/** Cấu hình chung của ứng dụng. */
public final class AppConfig {

    private AppConfig() {
    }

    /** Thư mục lưu file nhạc và ảnh upload, đặt ngoài project để không bị xóa khi build lại. */
    public static final String UPLOAD_DIR = System.getProperty("user.home") + "/music-uploads";

    /** Số bài hát hiện trên trang chủ. */
    public static final int HOME_SONG_LIMIT = 8;
}
