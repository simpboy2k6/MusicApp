package com.music.util;

/** Cấu hình chung của ứng dụng. */
public final class AppConfig {

    private AppConfig() {
    }

    /**
     * Thư mục lưu file nhạc và ảnh upload (B dùng cho upload và MediaServlet).
     * Đặt NGOÀI project để Eclipse không xóa mất khi Clean/Publish lại.
     * Mỗi máy có thể đổi đường dẫn này cho phù hợp, ví dụ "D:/music-uploads".
     */
    public static final String UPLOAD_DIR = System.getProperty("user.home") + "/music-uploads";

    /** Số bài hát hiện trên trang chủ. */
    public static final int HOME_SONG_LIMIT = 8;
}
