<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Artist" %>
<% request.setAttribute("pageTitle", "Ca sĩ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Artist> artists = (List<Artist>) request.getAttribute("artists");
%>

<h1>Ca sĩ</h1>

<% if (artists == null || artists.isEmpty()) { %>
    <div class="empty">Chưa có ca sĩ nào.</div>
<% } else { %>
    <div class="grid">
    <% for (Artist a : artists) { %>
        <a class="card artist-card" href="<%= ctx %>/artists?id=<%= a.getId() %>">
            <div class="artist-avatar"<% if (a.getImage() != null && !a.getImage().isEmpty()) { %> style="background-image: url('<%= ctx %>/media/<%= WebUtil.escape(a.getImage()) %>')"<% } %>></div>
            <div class="card-body">
                <span class="card-title"><%= WebUtil.escape(a.getName()) %></span>
                <% if (a.getCountry() != null && !a.getCountry().isEmpty()) { %>
                    <span class="card-meta"><%= WebUtil.escape(a.getCountry()) %></span>
                <% } %>
            </div>
        </a>
    <% } %>
    </div>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>