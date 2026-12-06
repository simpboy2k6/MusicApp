<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Hồ sơ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Hồ sơ của <%= WebUtil.escape(currentUser.getUsername()) %></h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">A</span></h3>
    <ul>
        <li>Hiện thông tin tài khoản đang đăng nhập (biến <code>currentUser</code> có sẵn từ header).</li>
        <li>Form sửa họ tên, email: POST <code>/user/profile</code> với <code>action=update</code>.</li>
        <li>Form đổi mật khẩu: POST <code>/user/profile</code> với <code>action=password</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
