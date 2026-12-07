<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Song" %>
<% request.setAttribute("pageTitle", "Bài hát yêu thích"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Song> songs = (List<Song>) request.getAttribute("songs");
%>

<h1>Bài hát yêu thích</h1>

<% if (songs == null || songs.isEmpty()) { %>
    <div class="empty">Bạn chưa có bài hát yêu thích nào.</div>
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
                </div>
                <form method="post" action="<%= ctx %>/user/favorites" style="margin-top: 10px;">
                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="songId" value="<%= s.getId() %>">
                    <button class="btn btn-outline btn-small" type="submit">Bỏ thích</button>
                </form>
            </div>
        </div>
    <% } %>
    </div>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>