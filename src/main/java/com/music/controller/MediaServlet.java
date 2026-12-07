package com.music.controller;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.util.AppConfig;

/**
 * Phụ trách: Hào.
 * GET /media/ten-file.mp3 -> đọc file trong AppConfig.UPLOAD_DIR và trả về cho trình duyệt.
 * Có hỗ trợ header Range để kéo được thanh tua của thẻ <audio>.
 */
@WebServlet("/media/*")
public class MediaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();                    // ví dụ "/abc123.mp3"
        String name = pathInfo == null ? "" : pathInfo.substring(1);
        // Chỉ nhận tên file đơn giản: chặn "../" để không đọc được file ngoài thư mục upload
        if (!name.matches("[A-Za-z0-9_-]+\\.[A-Za-z0-9]+")) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path file = Paths.get(AppConfig.UPLOAD_DIR).resolve(name);
        if (!Files.isRegularFile(file)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        resp.setContentType(mimeType(name));
        resp.setHeader("Accept-Ranges", "bytes");
        resp.setHeader("Cache-Control", "max-age=86400");

        long length = Files.size(file);
        long start = 0;
        long end = length - 1;

        // Trình duyệt gửi "Range: bytes=1000-" khi người dùng kéo thanh tua
        String range = req.getHeader("Range");
        if (range != null && range.startsWith("bytes=") && !range.contains(",")) {
            String[] parts = range.substring(6).split("-", 2);
            try {
                if (parts[0].isEmpty()) {                       // "bytes=-500": 500 byte cuối
                    start = Math.max(0, length - Long.parseLong(parts[1]));
                } else {
                    start = Long.parseLong(parts[0]);
                    if (parts.length > 1 && !parts[1].isEmpty()) {
                        end = Math.min(Long.parseLong(parts[1]), length - 1);
                    }
                }
            } catch (NumberFormatException e) {
                start = 0;
                end = length - 1;
            }
            if (start > end || start >= length) {
                resp.setHeader("Content-Range", "bytes */" + length);
                resp.sendError(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE);
                return;
            }
            resp.setStatus(HttpServletResponse.SC_PARTIAL_CONTENT);
            resp.setHeader("Content-Range", "bytes " + start + "-" + end + "/" + length);
        }

        long remaining = end - start + 1;
        resp.setContentLengthLong(remaining);
        try (RandomAccessFile raf = new RandomAccessFile(file.toFile(), "r")) {
            raf.seek(start);
            OutputStream out = resp.getOutputStream();
            byte[] buffer = new byte[8192];
            while (remaining > 0) {
                int n = raf.read(buffer, 0, (int) Math.min(buffer.length, remaining));
                if (n < 0) {
                    break;
                }
                out.write(buffer, 0, n);
                remaining -= n;
            }
        }
    }

    /** Lấy kiểu file theo cấu hình của Tomcat; Tomcat không biết (vd. webp, m4a) thì tự điền. */
    private String mimeType(String name) {
        String mime = getServletContext().getMimeType(name);
        if (mime != null) {
            return mime;
        }
        String ext = name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        switch (ext) {
            case "mp3": return "audio/mpeg";
            case "m4a": return "audio/mp4";
            case "ogg": return "audio/ogg";
            case "wav": return "audio/wav";
            case "webp": return "image/webp";
            default: return "application/octet-stream";
        }
    }
}
