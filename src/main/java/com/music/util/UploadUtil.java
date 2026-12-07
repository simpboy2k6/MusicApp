package com.music.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

import javax.servlet.http.Part;

/**
 * Lưu file upload vào AppConfig.UPLOAD_DIR. Phụ trách: Hào (Hoàng dùng lại cho ảnh ca sĩ).
 * Tên file được đổi thành chuỗi ngẫu nhiên để không trùng và không có dấu/khoảng trắng.
 *
 * Cách dùng trong Servlet (Servlet phải có @MultipartConfig, form phải có enctype="multipart/form-data"):
 *   String fileName = UploadUtil.save(req.getPart("image"), UploadUtil.IMAGE_TYPES);
 */
public final class UploadUtil {

    public static final String[] AUDIO_TYPES = {"mp3", "wav", "ogg", "m4a"};
    public static final String[] IMAGE_TYPES = {"jpg", "jpeg", "png", "webp", "gif"};

    private UploadUtil() {
    }

    /**
     * Lưu file và trả về tên file mới. Người dùng không chọn file thì trả về null.
     * Sai đuôi file thì ném IllegalArgumentException kèm câu báo lỗi tiếng Việt.
     */
    public static String save(Part part, String[] allowedTypes) throws IOException {
        if (part == null || part.getSize() == 0) {
            return null;
        }
        String original = part.getSubmittedFileName();
        int dot = original == null ? -1 : original.lastIndexOf('.');
        String ext = dot < 0 ? "" : original.substring(dot + 1).toLowerCase(Locale.ROOT);
        if (!Arrays.asList(allowedTypes).contains(ext)) {
            throw new IllegalArgumentException("Chỉ nhận file " + String.join(", ", allowedTypes) + ".");
        }

        Path dir = Paths.get(AppConfig.UPLOAD_DIR);
        Files.createDirectories(dir);
        String fileName = UUID.randomUUID().toString().replace("-", "") + "." + ext;
        try (InputStream in = part.getInputStream()) {
            Files.copy(in, dir.resolve(fileName));
        }
        return fileName;
    }

    /** Xóa file cũ (khi sửa bài hát có chọn file mới, hoặc khi xóa bài hát). Lỗi thì bỏ qua. */
    public static void delete(String fileName) {
        // Chỉ xóa tên file đơn giản do hàm save tạo ra, không bao giờ xóa file ngoài thư mục upload
        if (fileName == null || !fileName.matches("[A-Za-z0-9_-]+\\.[A-Za-z0-9]+")) {
            return;
        }
        try {
            Files.deleteIfExists(Paths.get(AppConfig.UPLOAD_DIR).resolve(fileName));
        } catch (IOException e) {
            // Không xóa được file cũ thì cũng không ảnh hưởng dữ liệu, bỏ qua.
        }
    }
}
