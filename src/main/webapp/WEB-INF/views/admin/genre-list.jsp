<%-- ===== TRANG MẪU: danh sách có nút Sửa / Xóa. Copy cho bài hát (B), ca sĩ (C), tài khoản (A). ===== --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Genre" %>
<% request.setAttribute("pageTitle", "Quản lý thể loại"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Genre> genres = (List<Genre>) request.getAttribute("genres");
%>

<div class="toolbar">
    <h1>Quản lý thể loại</h1>
    <a class="btn" href="<%= ctx %>/admin/genres?action=add">+ Thêm thể loại</a>
</div>

<% if (genres.isEmpty()) { %>
    <div class="empty">Chưa có thể loại nào.</div>
<% } else { %>
    <table class="table">
        <thead>
            <tr><th>ID</th><th>Tên thể loại</th><th></th></tr>
        </thead>
        <tbody>
        <% for (Genre g : genres) { %>
            <tr>
                <td><%= g.getId() %></td>
                <td><%= WebUtil.escape(g.getName()) %></td>
                <td class="actions">
                    <a class="btn btn-outline btn-small" href="<%= ctx %>/admin/genres?action=edit&id=<%= g.getId() %>">Sửa</a>
                    <%-- Xóa bằng form POST, không dùng link GET --%>
                    <form class="inline-form" method="post" action="<%= ctx %>/admin/genres"
                          onsubmit="return confirm('Xóa thể loại này?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= g.getId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Xóa</button>
                    </form>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
