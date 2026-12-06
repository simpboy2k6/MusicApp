<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Quản lý tài khoản"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Quản lý tài khoản</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">A</span></h3>
    <ul>
        <li>Copy <code>admin/genre-list.jsp</code>, đổi sang bảng tài khoản: tên đăng nhập, họ tên, email, quyền.</li>
        <li>Đổi quyền USER/ADMIN bằng form POST <code>action=role</code>; xóa bằng form POST <code>action=delete</code>.</li>
        <li>Không hiện nút Xóa ở dòng của chính admin đang đăng nhập.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
