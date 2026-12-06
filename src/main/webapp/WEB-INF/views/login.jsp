<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Đăng nhập"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    String error = (String) request.getAttribute("error");
    String next = request.getParameter("next");
    String username = request.getParameter("username");
%>

<h1>Đăng nhập</h1>

<form class="form" method="post" action="<%= ctx %>/login">
    <% if (error != null) { %>
        <div class="alert alert-error"><%= WebUtil.escape(error) %></div>
    <% } %>
    <input type="hidden" name="next" value="<%= WebUtil.escape(next) %>">

    <div class="form-row">
        <label for="username">Tên đăng nhập</label>
        <input id="username" name="username" value="<%= WebUtil.escape(username) %>" required autofocus>
    </div>
    <div class="form-row">
        <label for="password">Mật khẩu</label>
        <input id="password" type="password" name="password" required>
    </div>
    <div class="form-actions">
        <button class="btn" type="submit">Đăng nhập</button>
        <a class="btn btn-outline" href="<%= ctx %>/register">Chưa có tài khoản? Đăng ký</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
