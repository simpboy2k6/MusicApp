<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Không có quyền"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="empty">
    <h1>403 – Bạn không có quyền vào trang này</h1>
    <p>Trang này chỉ dành cho quản trị viên.</p>
    <p><a class="btn" href="<%= ctx %>/home">Về trang chủ</a></p>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
