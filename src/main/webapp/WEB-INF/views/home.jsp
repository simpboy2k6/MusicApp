<%-- Trang chủ: các bài hát mới thêm (HomeServlet gửi sang "songs"). Phụ trách: Hào. --%>
<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Trang chủ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="toolbar">
    <h1>Bài hát mới</h1>
    <a class="btn btn-outline" href="<%= ctx %>/songs">Xem tất cả</a>
</div>

<jsp:include page="/WEB-INF/views/common/song-cards.jsp" />

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
