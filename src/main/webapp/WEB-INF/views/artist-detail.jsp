<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.music.model.Artist" %>
<%
    Artist artist = (Artist) request.getAttribute("artist");
    request.setAttribute("pageTitle", artist.getName());
%>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="artist-header">
    <div class="artist-avatar big"<% if (artist.getImage() != null && !artist.getImage().isEmpty()) { %> style="background-image: url('<%= ctx %>/media/<%= WebUtil.escape(artist.getImage()) %>')"<% } %>></div>
    <div>
        <h1><%= WebUtil.escape(artist.getName()) %></h1>
        <% if (artist.getCountry() != null && !artist.getCountry().isEmpty()) { %>
            <p class="song-meta">Quốc gia: <%= WebUtil.escape(artist.getCountry()) %></p>
        <% } %>
        <% if (artist.getBio() != null && !artist.getBio().isEmpty()) { %>
            <p><%= WebUtil.escape(artist.getBio()).replace("\n", "<br>") %></p>
        <% } %>
    </div>
</div>

<h2>Bài hát của <%= WebUtil.escape(artist.getName()) %></h2>
<jsp:include page="/WEB-INF/views/common/song-cards.jsp" />

<%@ include file="/WEB-INF/views/common/footer.jsp" %>