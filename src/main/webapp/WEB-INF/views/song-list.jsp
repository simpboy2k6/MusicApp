<%-- Danh sách tất cả bài hát (SongServlet gửi sang "songs"). Phụ trách: Hào. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Tất cả bài hát</h1>

<jsp:include page="/WEB-INF/views/common/song-cards.jsp" />

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
