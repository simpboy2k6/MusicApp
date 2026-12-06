package com.music.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.music.model.User;

/**
 * Chỉ cho ADMIN vào /admin/*. Chạy SAU AuthFilter nên lúc này chắc chắn đã đăng nhập.
 * Kiểm tra ở server là bắt buộc: chỉ ẩn nút trên giao diện thì user vẫn gõ thẳng URL vào được.
 */
public class AdminFilter implements Filter {

    // init và destroy bắt buộc phải có trên Tomcat 8.5 (Servlet 3.1), dù để trống.
    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void destroy() {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("currentUser");
        if (user != null && user.isAdmin()) {
            chain.doFilter(request, response);
        } else {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN); // hiện trang error/403.jsp
        }
    }
}
