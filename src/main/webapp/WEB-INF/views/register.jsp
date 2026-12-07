<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Đăng ký"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<% String error = (String) request.getAttribute("error"); %>

<h1>Đăng ký tài khoản</h1>

<form class="form" method="post" action="<%= ctx %>/register">
    <% if (error != null) { %>
        <div class="alert alert-error"><%= WebUtil.escape(error) %></div>
    <% } %>

    <div class="form-row">
        <label for="username">Tên đăng nhập</label>
        <input id="username" name="username" maxlength="50" required autofocus
               value="<%= WebUtil.escape(request.getParameter("username")) %>">
    </div>
    <div class="form-row">
        <label for="password">Mật khẩu (tối thiểu 6 ký tự)</label>
        <input id="password" name="password" type="password" minlength="6" required>
    </div>
    <div class="form-row">
        <label for="confirm">Nhập lại mật khẩu</label>
        <input id="confirm" name="confirm" type="password" minlength="6" required>
    </div>
    <div class="form-row">
        <label for="fullName">Họ tên</label>
        <input id="fullName" name="fullName" maxlength="100"
               value="<%= WebUtil.escape(request.getParameter("fullName")) %>">
    </div>
    <div class="form-row">
        <label for="email">Email</label>
        <input id="email" name="email" type="email" maxlength="100"
               value="<%= WebUtil.escape(request.getParameter("email")) %>">
    </div>

    <div class="form-actions">
        <button class="btn" type="submit">Đăng ký</button>
        <a class="btn btn-outline" href="<%= ctx %>/login">Đã có tài khoản? Đăng nhập</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
