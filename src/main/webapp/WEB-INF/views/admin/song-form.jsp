<%-- Một form dùng chung cho Thêm và Sửa bài hát, có upload file nhạc và ảnh bìa. Phụ trách: Hào. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Song, com.music.model.Artist, com.music.model.Genre" %>
<%
    Song song = (Song) request.getAttribute("song");
    boolean editing = song != null && song.getId() > 0;
    request.setAttribute("pageTitle", editing ? "Sửa bài hát" : "Thêm bài hát");
%>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Artist> artists = (List<Artist>) request.getAttribute("artists");
    @SuppressWarnings("unchecked")
    List<Genre> genres = (List<Genre>) request.getAttribute("genres");
    String error = (String) request.getAttribute("error");

    // Giá trị đang có (khi sửa, hoặc khi form bị báo lỗi và hiện lại)
    String title = song == null ? "" : song.getTitle();
    int artistId = song == null ? 0 : song.getArtistId();
    int genreId = song == null ? 0 : song.getGenreId();
    String year = song == null || song.getReleaseYear() == null ? "" : String.valueOf(song.getReleaseYear());
    String description = song == null || song.getDescription() == null ? "" : song.getDescription();
%>

<h1><%= editing ? "Sửa bài hát" : "Thêm bài hát" %></h1>

<%-- Có upload file nên form phải là multipart/form-data --%>
<form class="form" method="post" action="<%= ctx %>/admin/songs" enctype="multipart/form-data">
    <% if (error != null) { %>
        <div class="alert alert-error"><%= WebUtil.escape(error) %></div>
    <% } %>

    <input type="hidden" name="action" value="<%= editing ? "edit" : "add" %>">
    <% if (editing) { %>
        <input type="hidden" name="id" value="<%= song.getId() %>">
    <% } %>

    <div class="form-row">
        <label for="title">Tên bài hát</label>
        <input id="title" name="title" maxlength="150" required value="<%= WebUtil.escape(title) %>">
    </div>

    <div class="form-row">
        <label for="artistId">Ca sĩ</label>
        <select id="artistId" name="artistId" required>
            <option value="">-- Chọn ca sĩ --</option>
            <% for (Artist a : artists) { %>
                <option value="<%= a.getId() %>"<%= a.getId() == artistId ? " selected" : "" %>><%= WebUtil.escape(a.getName()) %></option>
            <% } %>
        </select>
        <% if (artists.isEmpty()) { %>
            <p class="muted">Chưa có ca sĩ nào. Thêm ở trang <a href="<%= ctx %>/admin/artists">Quản lý ca sĩ</a> trước.</p>
        <% } %>
    </div>

    <div class="form-row">
        <label for="genreId">Thể loại</label>
        <select id="genreId" name="genreId" required>
            <option value="">-- Chọn thể loại --</option>
            <% for (Genre g : genres) { %>
                <option value="<%= g.getId() %>"<%= g.getId() == genreId ? " selected" : "" %>><%= WebUtil.escape(g.getName()) %></option>
            <% } %>
        </select>
    </div>

    <div class="form-row">
        <label for="releaseYear">Năm phát hành</label>
        <input id="releaseYear" name="releaseYear" type="number" min="1900" max="2100" value="<%= year %>">
    </div>

    <div class="form-row">
        <label for="description">Mô tả</label>
        <textarea id="description" name="description" rows="4"><%= WebUtil.escape(description) %></textarea>
    </div>

    <div class="form-row">
        <label for="audio">File nhạc (mp3, wav, ogg, m4a; tối đa 20 MB)</label>
        <input id="audio" name="audio" type="file" accept="audio/*">
        <% if (editing && song.getAudioFile() != null) { %>
            <p class="muted">Đang có file nhạc. Chọn file mới nếu muốn thay.</p>
            <audio class="player" controls preload="none" src="<%= ctx %>/media/<%= WebUtil.escape(song.getAudioFile()) %>"></audio>
        <% } %>
    </div>

    <div class="form-row">
        <label for="cover">Ảnh bìa (jpg, png, webp, gif)</label>
        <input id="cover" name="cover" type="file" accept="image/*">
        <% if (editing && song.getCoverImage() != null) { %>
            <p class="muted">Đang có ảnh bìa. Chọn ảnh mới nếu muốn thay.</p>
            <img src="<%= ctx %>/media/<%= WebUtil.escape(song.getCoverImage()) %>" alt="Ảnh bìa hiện tại"
                 style="width: 120px; height: 120px; object-fit: cover; border-radius: 8px;">
        <% } %>
    </div>

    <div class="form-actions">
        <button class="btn" type="submit">Lưu</button>
        <a class="btn btn-outline" href="<%= ctx %>/admin/songs">Hủy</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
