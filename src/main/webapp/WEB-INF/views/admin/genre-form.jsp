<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.music.model.Artist" %>
<%
    Artist artist = (Artist) request.getAttribute("artist");
    boolean editing = artist != null && artist.getId() > 0;
    request.setAttribute("pageTitle", editing ? "Sửa ca sĩ" : "Thêm ca sĩ");
%>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    String error = (String) request.getAttribute("error");
    String name = artist == null ? "" : artist.getName();
    String country = artist == null || artist.getCountry() == null ? "" : artist.getCountry();
    String bio = artist == null || artist.getBio() == null ? "" : artist.getBio();
%>

<h1><%= editing ? "Sửa ca sĩ" : "Thêm ca sĩ" %></h1>

<form class="form" method="post" action="<%= ctx %>/admin/artists" enctype="multipart/form-data">
    <% if (error != null) { %>
        <div class="alert alert-error"><%= WebUtil.escape(error) %></div>
    <% } %>

    <input type="hidden" name="action" value="<%= editing ? "edit" : "add" %>">
    <% if (editing) { %>
        <input type="hidden" name="id" value="<%= artist.getId() %>">
    <% } %>

    <div class="form-row">
        <label for="name">Tên ca sĩ</label>
        <input id="name" name="name" maxlength="100" required autofocus
               value="<%= WebUtil.escape(name) %>">
    </div>

    <div class="form-row">
        <label for="country">Quốc gia</label>
        <input id="country" name="country" maxlength="50"
               value="<%= WebUtil.escape(country) %>">
    </div>

    <div class="form-row">
        <label for="bio">Tiểu sử</label>
        <textarea id="bio" name="bio" rows="4"><%= WebUtil.escape(bio) %></textarea>
    </div>

    <div class="form-row">
        <label for="image">Ảnh ca sĩ (jpg, png, webp, gif)</label>
        <input id="image" name="image" type="file" accept="image/*">
        <% if (editing && artist.getImage() != null && !artist.getImage().isEmpty()) { %>
            <p class="muted">Đang có ảnh. Chọn ảnh mới nếu muốn thay.</p>
            <img src="<%= ctx %>/media/<%= WebUtil.escape(artist.getImage()) %>" alt="Ảnh ca sĩ hiện tại"
                 style="width: 120px; height: 120px; object-fit: cover; border-radius: 50%;">
        <% } %>
    </div>

    <div class="form-actions">
        <button class="btn" type="submit">Lưu</button>
        <a class="btn btn-outline" href="<%= ctx %>/admin/artists">Hủy</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>