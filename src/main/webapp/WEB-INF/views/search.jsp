<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Genre, com.music.model.Song" %>
<% request.setAttribute("pageTitle", "Tìm kiếm"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Genre> genres = (List<Genre>) request.getAttribute("genres");
    @SuppressWarnings("unchecked")
    List<Song> songs = (List<Song>) request.getAttribute("songs");
    String q = (String) request.getAttribute("q");
    if (q == null) q = "";
    Integer selectedGenre = (Integer) request.getAttribute("genre");
    int genreId = selectedGenre == null ? 0 : selectedGenre;
    Boolean searchedAttr = (Boolean) request.getAttribute("searched");
    boolean searched = searchedAttr != null && searchedAttr;
%>

<h1>Tìm kiếm bài hát</h1>

<form class="search-form" method="get" action="<%= ctx %>/search">
    <input type="text" name="q" placeholder="Nhập tên bài hát hoặc tên ca sĩ..."
           value="<%= WebUtil.escape(q) %>">
    <select name="genre">
        <option value="0">-- Tất cả thể loại --</option>
        <% if (genres != null) {
               for (Genre g : genres) { %>
            <option value="<%= g.getId() %>"<%= g.getId() == genreId ? " selected" : "" %>>
                <%= WebUtil.escape(g.getName()) %>
            </option>
        <%     }
           } %>
    </select>
    <button class="btn" type="submit">Tìm kiếm</button>
</form>

<% if (searched) { %>
    <% if (q.isEmpty() && genreId == 0) { %>
        <div class="empty">Hãy nhập từ khóa hoặc chọn thể loại để tìm kiếm.</div>
    <% } else if (songs == null || songs.isEmpty()) { %>
        <div class="empty">Không tìm thấy bài hát nào phù hợp.</div>
    <% } else { %>
        <p class="muted">Tìm thấy <strong><%= songs.size() %></strong> bài hát:</p>
        <jsp:include page="/WEB-INF/views/common/song-cards.jsp" />
    <% } %>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>