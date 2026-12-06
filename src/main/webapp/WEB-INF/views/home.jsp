<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Song" %>
<% request.setAttribute("pageTitle", "Trang chủ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Song> songs = (List<Song>) request.getAttribute("songs");
%>

<h1>Bài hát mới</h1>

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

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
