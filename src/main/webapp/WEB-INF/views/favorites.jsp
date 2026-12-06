<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Yêu thích"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Bài hát yêu thích</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">C</span></h3>
    <ul>
        <li>Lấy <code>songs</code> do <code>FavoriteServlet</code> gửi sang (bài yêu thích của <code>currentUser</code>).</li>
        <li>Mỗi bài có nút "Bỏ thích" (form POST, <code>action=remove</code>).</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
