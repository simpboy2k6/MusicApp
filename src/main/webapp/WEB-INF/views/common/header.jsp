<%--
    Phần đầu trang dùng chung. Mỗi trang nhúng bằng:
        <% request.setAttribute("pageTitle", "Tên trang"); %>
        <%@ include file="/WEB-INF/views/common/header.jsp" %>
    Sau khi nhúng, trang dùng được 2 biến: ctx (context path) và currentUser (null nếu chưa đăng nhập).
    File này chỉ A sửa. Ai cần thêm mục menu thì nhắn A.
--%>
<%@ page import="com.music.model.User, com.music.util.WebUtil" %>
<%
    String ctx = request.getContextPath();
    User currentUser = (User) session.getAttribute("currentUser");
    Object titleAttr = request.getAttribute("pageTitle");
    String pageTitle = titleAttr == null ? "MusicWeb" : titleAttr + " | MusicWeb";

    // Thông báo một lần (flash): Servlet đặt vào session trước khi redirect, hiện xong thì xóa.
    String flash = (String) session.getAttribute("flash");
    String flashError = (String) session.getAttribute("flashError");
    session.removeAttribute("flash");
    session.removeAttribute("flashError");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><%= WebUtil.escape(pageTitle) %></title>
    <link rel="stylesheet" href="<%= ctx %>/assets/css/style.css">
</head>
<body>
<header class="site-header">
    <div class="container nav">
        <a class="logo" href="<%= ctx %>/home">MusicWeb</a>
        <nav class="menu">
            <a href="<%= ctx %>/songs">Bài hát</a>
            <a href="<%= ctx %>/artists">Ca sĩ</a>
            <a href="<%= ctx %>/search">Tìm kiếm</a>
            <% if (currentUser != null && !currentUser.isAdmin()) { %>
                <a href="<%= ctx %>/user/favorites">Yêu thích</a>
            <% } %>
        </nav>
        <div class="account">
            <% if (currentUser == null) { %>
                <a href="<%= ctx %>/login">Đăng nhập</a>
                <a class="btn btn-small" href="<%= ctx %>/register">Đăng ký</a>
            <% } else { %>
                <a href="<%= ctx %>/user/profile">Xin chào, <%= WebUtil.escape(currentUser.getUsername()) %></a>
                <a href="<%= ctx %>/logout">Đăng xuất</a>
            <% } %>
        </div>
    </div>
    <% if (currentUser != null && currentUser.isAdmin()) { %>
    <div class="admin-bar">
        <div class="container">
            <strong>Quản trị:</strong>
            <a href="<%= ctx %>/admin/songs">Bài hát</a>
            <a href="<%= ctx %>/admin/artists">Ca sĩ</a>
            <a href="<%= ctx %>/admin/genres">Thể loại</a>
            <a href="<%= ctx %>/admin/users">Tài khoản</a>
        </div>
    </div>
    <% } %>
</header>
<main class="container page">
<% if (flash != null) { %>
    <div class="alert alert-success"><%= WebUtil.escape(flash) %></div>
<% } %>
<% if (flashError != null) { %>
    <div class="alert alert-error"><%= WebUtil.escape(flashError) %></div>
<% } %>
