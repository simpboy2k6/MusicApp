<%--
    Lưới thẻ bài hát dùng chung (trang chủ, danh sách bài hát, chi tiết ca sĩ, tìm kiếm).
    Cách dùng: Servlet đặt request attribute "songs" (List<Song>), trong JSP viết
        <jsp:include page="/WEB-INF/views/common/song-cards.jsp" />
    Phụ trách: Hào.
--%>
<%@ page import="java.util.List, com.music.model.Song, com.music.util.WebUtil" %>
<%
    String ctx = request.getContextPath();
    @SuppressWarnings("unchecked")
    List<Song> songs = (List<Song>) request.getAttribute("songs");
%>
<% if (songs == null || songs.isEmpty()) { %>
    <div class="empty">Chưa có bài hát nào.</div>
<% } else { %>
    <div class="grid">
    <% for (Song s : songs) { %>
        <div class="card">
            <a href="<%= ctx %>/songs?id=<%= s.getId() %>">
                <div class="card-cover"<% if (s.getCoverImage() != null) { %> style="background-image: url('<%= ctx %>/media/<%= WebUtil.escape(s.getCoverImage()) %>')"<% } %>></div>
            </a>
            <div class="card-body">
                <a class="card-title" href="<%= ctx %>/songs?id=<%= s.getId() %>"><%= WebUtil.escape(s.getTitle()) %></a>
                <div class="card-meta">
                    <a href="<%= ctx %>/artists?id=<%= s.getArtistId() %>"><%= WebUtil.escape(s.getArtistName()) %></a>
                    · <%= WebUtil.escape(s.getGenreName()) %>
                    <% if (s.getReleaseYear() != null) { %> · <%= s.getReleaseYear() %><% } %>
                </div>
            </div>
        </div>
    <% } %>
    </div>
<% } %>
