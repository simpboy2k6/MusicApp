package com.music.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/**
 * Đặt UTF-8 cho mọi request và response để tiếng Việt có dấu không bị lỗi.
 * Khai báo trong web.xml (không dùng @WebFilter) để chắc chắn filter này chạy ĐẦU TIÊN.
 */
public class EncodingFilter implements Filter {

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
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        chain.doFilter(request, response);
    }
}
