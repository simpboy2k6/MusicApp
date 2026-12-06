package com.music.util;

/** Các hàm nhỏ dùng chung cho Servlet và JSP. */
public final class WebUtil {

    private WebUtil() {
    }

    /**
     * Đổi các ký tự đặc biệt HTML (&lt; &gt; &amp; " ') để in dữ liệu người dùng nhập ra trang
     * mà không bị chèn mã (XSS). Trong JSP luôn in dữ liệu từ CSDL qua hàm này:
     *   <%= WebUtil.escape(song.getTitle()) %>
     */
    public static String escape(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length() + 16);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '<': sb.append("&lt;"); break;
                case '>': sb.append("&gt;"); break;
                case '&': sb.append("&amp;"); break;
                case '"': sb.append("&quot;"); break;
                case '\'': sb.append("&#39;"); break;
                default: sb.append(c);
            }
        }
        return sb.toString();
    }

    /** Đổi tham số dạng chuỗi sang số; sai định dạng hoặc thiếu thì trả về giá trị mặc định. */
    public static int parseInt(String value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /** Cắt khoảng trắng hai đầu; null thì trả về chuỗi rỗng. */
    public static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
