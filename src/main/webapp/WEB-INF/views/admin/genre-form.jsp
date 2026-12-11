<%-- ===== TRANG MẪU: một form dùng chung cho Thêm và Sửa. Có id > 0 là đang sửa. ===== --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.music.model.Genre" %>
<%
    Genre genre = (Genre) request.getAttribute("genre");
    boolean editing = genre != null && genre.getId() > 0;
    request.setAttribute("pageTitle", editing ? "Sửa thể loại" : "Thêm thể loại");
%>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<% String error = (String) request.getAttribute("error"); %>

<h1><%= editing ? "Sửa thể loại" : "Thêm thể loại" %></h1>

<form class="form" method="post" action="<%= ctx %>/admin/genres">
    <% if (error != null) { %>
        <div class="alert alert-error"><%= WebUtil.escape(error) %></div>
    <% } %>

    <input type="hidden" name="action" value="<%= editing ? "edit" : "add" %>">
    <% if (editing) { %>
        <input type="hidden" name="id" value="<%= genre.getId() %>">
    <% } %>

    <div class="form-row">
        <label for="name">Tên thể loại</label>
        <input id="name" name="name" maxlength="50" required autofocus
               value="<%= genre == null ? "" : WebUtil.escape(genre.getName()) %>">
    </div>

    <div class="form-actions">
        <button class="btn" type="submit">Lưu</button>
        <a class="btn btn-outline" href="<%= ctx %>/admin/genres">Hủy</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
