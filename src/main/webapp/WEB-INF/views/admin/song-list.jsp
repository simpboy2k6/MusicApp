<%-- Danh sách bài hát cho admin, có nút Sửa / Xóa. Phụ trách: Hào. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Song" %>
<% request.setAttribute("pageTitle", "Quản lý bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Song> songs = (List<Song>) request.getAttribute("songs");
%>

<div class="toolbar">
    <h1>Quản lý bài hát</h1>
    <a class="btn" href="<%= ctx %>/admin/songs?action=add">+ Thêm bài hát</a>
</div>

<% if (songs.isEmpty()) { %>
    <div class="empty">Chưa có bài hát nào.</div>
<% } else { %>
    <table class="table">
        <thead>
            <tr><th>ID</th><th>Tên bài hát</th><th>Ca sĩ</th><th>Thể loại</th><th>Năm</th><th>File nhạc</th><th>Ảnh bìa</th><th></th></tr>
        </thead>
        <tbody>
        <% for (Song s : songs) { %>
            <tr>
                <td><%= s.getId() %></td>
                <td><a href="<%= ctx %>/songs?id=<%= s.getId() %>"><%= WebUtil.escape(s.getTitle()) %></a></td>
                <td><%= WebUtil.escape(s.getArtistName()) %></td>
                <td><%= WebUtil.escape(s.getGenreName()) %></td>
                <td><%= s.getReleaseYear() == null ? "" : s.getReleaseYear() %></td>
                <td><%= s.getAudioFile() == null ? "<span class=\"muted\">Chưa có</span>" : "Có" %></td>
                <td><%= s.getCoverImage() == null ? "<span class=\"muted\">Chưa có</span>" : "Có" %></td>
                <td class="actions">
                    <a class="btn btn-outline btn-small" href="<%= ctx %>/admin/songs?action=edit&id=<%= s.getId() %>">Sửa</a>
                    <%-- Xóa bằng form POST, không dùng link GET --%>
                    <form class="inline-form" method="post" action="<%= ctx %>/admin/songs"
                          onsubmit="return confirm('Xóa bài hát này? File nhạc và ảnh bìa cũng bị xóa.');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= s.getId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Xóa</button>
                    </form>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
