<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.net.URLEncoder, java.nio.charset.StandardCharsets, com.music.model.Song, com.music.model.User" %>
<%
    String favCtx = request.getContextPath();
    User favUser = (User) session.getAttribute("currentUser");
    Song favSong = (Song) request.getAttribute("song");
    Boolean favAttr = (Boolean) request.getAttribute("isFavorite");
    boolean isFavorite = favAttr != null && favAttr;
%>
<% if (favSong != null) { %>
<div class="favorite-box">
    <% if (favUser == null) { 
        String returnUrl = URLEncoder.encode("/songs?id=" + favSong.getId(), StandardCharsets.UTF_8.name());
    %>
        <a class="btn btn-outline" href="<%= favCtx %>/login?next=<%= returnUrl %>">♡ Yêu thích</a>
    <% } else if (!favUser.isAdmin()) { %>
        <form class="inline-form" method="post" action="<%= favCtx %>/user/favorites">
            <input type="hidden" name="songId" value="<%= favSong.getId() %>">
            <input type="hidden" name="redirect" value="detail">
            <% if (isFavorite) { %>
                <input type="hidden" name="action" value="remove">
                <button class="btn btn-outline" type="submit">♥ Bỏ yêu thích</button>
            <% } else { %>
                <input type="hidden" name="action" value="add">
                <button class="btn" type="submit">♡ Yêu thích</button>
            <% } %>
        </form>
    <% } %>
</div>
<% } %>