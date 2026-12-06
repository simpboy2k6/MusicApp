<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Không tìm thấy"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="empty">
    <h1>404 – Không tìm thấy trang</h1>
    <p>Đường dẫn không đúng, hoặc dữ liệu đã bị xóa.</p>
    <p><a class="btn" href="<%= ctx %>/home">Về trang chủ</a></p>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
