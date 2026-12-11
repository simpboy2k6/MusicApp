<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% request.setAttribute("pageTitle", "Hồ sơ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    User profile = (User) request.getAttribute("profile");
    String fullName = profile.getFullName() == null ? "" : profile.getFullName();
    String email = profile.getEmail() == null ? "" : profile.getEmail();
%>

<h1>Hồ sơ của <%= WebUtil.escape(profile.getUsername()) %></h1>
<p class="muted">
    Quyền: <%= profile.isAdmin() ? "Quản trị viên" : "Người dùng" %>
    <% if (profile.getCreatedAt() != null) { %>
        · Tham gia ngày <%= new SimpleDateFormat("dd/MM/yyyy").format(profile.getCreatedAt()) %>
    <% } %>
</p>

<div class="two-cols">
    <form class="form" method="post" action="<%= ctx %>/user/profile">
        <h2>Thông tin cá nhân</h2>
        <input type="hidden" name="action" value="update">
        <div class="form-row">
            <label for="fullName">Họ tên</label>
            <input id="fullName" name="fullName" maxlength="100" value="<%= WebUtil.escape(fullName) %>">
        </div>
        <div class="form-row">
            <label for="email">Email</label>
            <input id="email" name="email" type="email" maxlength="100" value="<%= WebUtil.escape(email) %>">
        </div>
        <button class="btn" type="submit">Lưu thông tin</button>
    </form>

    <form class="form" method="post" action="<%= ctx %>/user/profile">
        <h2>Đổi mật khẩu</h2>
        <input type="hidden" name="action" value="password">
        <div class="form-row">
            <label for="oldPassword">Mật khẩu hiện tại</label>
            <input id="oldPassword" name="oldPassword" type="password" required>
        </div>
        <div class="form-row">
            <label for="newPassword">Mật khẩu mới (tối thiểu 6 ký tự)</label>
            <input id="newPassword" name="newPassword" type="password" minlength="6" required>
        </div>
        <div class="form-row">
            <label for="confirm">Nhập lại mật khẩu mới</label>
            <input id="confirm" name="confirm" type="password" minlength="6" required>
        </div>
        <button class="btn" type="submit">Đổi mật khẩu</button>
    </form>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>