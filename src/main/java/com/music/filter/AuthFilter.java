package com.music.filter;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Chặn các trang /user/* và /admin/* khi chưa đăng nhập.
 * Chưa đăng nhập thì chuyển về /login, kèm tham số next để đăng nhập xong quay lại đúng trang.
 */
public class AuthFilter implements Filter {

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
        boolean loggedIn = session != null && session.getAttribute("currentUser") != null;
        if (loggedIn) {
            chain.doFilter(request, response);
            return;
        }

        String next = req.getRequestURI().substring(req.getContextPath().length());
        if ("GET".equalsIgnoreCase(req.getMethod()) && req.getQueryString() != null) {
            next += "?" + req.getQueryString();
        }
        resp.sendRedirect(req.getContextPath() + "/login?next="
                + URLEncoder.encode(next, StandardCharsets.UTF_8.name()));
    }
}
