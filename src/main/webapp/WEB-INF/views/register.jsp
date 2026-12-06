<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Đăng ký"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Đăng ký tài khoản</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">A</span></h3>
    <ul>
        <li>Form POST tới <code>/register</code>: tên đăng nhập, mật khẩu, nhập lại mật khẩu, họ tên, email.</li>
        <li>Báo lỗi khi bỏ trống, hai mật khẩu khác nhau, tên đăng nhập đã có (<code>UserDAO.existsUsername</code>).</li>
        <li>Đăng ký xong: đặt <code>flash</code> "Đăng ký thành công" rồi chuyển về <code>/login</code>.</li>
        <li>Xem mẫu form ở <code>admin/genre-form.jsp</code> và <code>login.jsp</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
