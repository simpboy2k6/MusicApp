<%-- Chi tiết bài hát + trình phát nhạc (SongServlet gửi sang "song"). Phụ trách: Hào. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.music.model.Song" %>
<%
    Song song = (Song) request.getAttribute("song");
    request.setAttribute("pageTitle", song.getTitle());
%>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="song-detail">
    <div class="song-cover"<% if (song.getCoverImage() != null) { %> style="background-image: url('<%= ctx %>/media/<%= WebUtil.escape(song.getCoverImage()) %>')"<% } %>></div>

    <div class="song-info">
        <h1><%= WebUtil.escape(song.getTitle()) %></h1>
        <p class="song-meta">
            Ca sĩ: <a href="<%= ctx %>/artists?id=<%= song.getArtistId() %>"><%= WebUtil.escape(song.getArtistName()) %></a>
            · Thể loại: <%= WebUtil.escape(song.getGenreName()) %>
            <% if (song.getReleaseYear() != null) { %> · Năm: <%= song.getReleaseYear() %><% } %>
        </p>

        <% if (song.getAudioFile() != null) { %>
            <audio class="player" controls preload="metadata"
                   src="<%= ctx %>/media/<%= WebUtil.escape(song.getAudioFile()) %>">
                Trình duyệt không hỗ trợ phát nhạc.
            </audio>
        <% } else { %>
            <p class="muted">Bài hát này chưa có file nhạc.</p>
        <% } %>

        <% if (song.getDescription() != null && !song.getDescription().isEmpty()) { %>
            <p><%= WebUtil.escape(song.getDescription()).replace("\n", "<br>") %></p>
        <% } %>

        <%-- Nút yêu thích: Hoàng viết --%>
        <jsp:include page="/WEB-INF/views/common/favorite-button.jsp" />
    </div>
</div>

<%-- Khung bình luận: Khoa viết --%>
<jsp:include page="/WEB-INF/views/common/comment-box.jsp" />

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
