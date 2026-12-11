<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, java.text.SimpleDateFormat" %>
<% request.setAttribute("pageTitle", "Quản lý tài khoản"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<User> users = (List<User>) request.getAttribute("users");
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
%>

<h1>Quản lý tài khoản</h1>

<table class="table">
    <thead>
        <tr><th>ID</th><th>Tên đăng nhập</th><th>Họ tên</th><th>Email</th><th>Ngày tạo</th><th>Quyền</th><th></th></tr>
    </thead>
    <tbody>
    <% for (User u : users) {
           boolean isMe = u.getId() == currentUser.getId();
    %>
        <tr>
            <td><%= u.getId() %></td>
            <td><%= WebUtil.escape(u.getUsername()) %><%= isMe ? " <span class=\"muted\">(bạn)</span>" : "" %></td>
            <td><%= WebUtil.escape(u.getFullName()) %></td>
            <td><%= WebUtil.escape(u.getEmail()) %></td>
            <td><%= u.getCreatedAt() == null ? "" : dateFormat.format(u.getCreatedAt()) %></td>
            <td>
                <% if (isMe) { %>
                    <%= u.getRole() %>
                <% } else { %>
                    <form class="inline-form" method="post" action="<%= ctx %>/admin/users">
                        <input type="hidden" name="action" value="role">
                        <input type="hidden" name="id" value="<%= u.getId() %>">
                        <select name="role">
                            <option value="USER"<%= u.isAdmin() ? "" : " selected" %>>USER</option>
                            <option value="ADMIN"<%= u.isAdmin() ? " selected" : "" %>>ADMIN</option>
                        </select>
                        <button class="btn btn-outline btn-small" type="submit">Đổi</button>
                    </form>
                <% } %>
            </td>
            <td class="actions">
                <% if (!isMe) { %>
                    <form class="inline-form" method="post" action="<%= ctx %>/admin/users"
                          onsubmit="return confirm('Xóa tài khoản này? Bình luận và yêu thích của họ cũng bị xóa.');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= u.getId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Xóa</button>
                    </form>
                <% } %>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>