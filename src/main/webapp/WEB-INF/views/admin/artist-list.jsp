<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, com.music.model.Artist" %>
<% request.setAttribute("pageTitle", "Quản lý ca sĩ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%
    @SuppressWarnings("unchecked")
    List<Artist> artists = (List<Artist>) request.getAttribute("artists");
%>

<div class="toolbar">
    <h1>Quản lý ca sĩ</h1>
    <a class="btn" href="<%= ctx %>/admin/artists?action=add">+ Thêm ca sĩ</a>
</div>

<% if (artists == null || artists.isEmpty()) { %>
    <div class="empty">Chưa có ca sĩ nào.</div>
<% } else { %>
    <table class="table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Ảnh</th>
                <th>Tên ca sĩ</th>
                <th>Quốc gia</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
        <% for (Artist a : artists) { %>
            <tr>
                <td><%= a.getId() %></td>
                <td>
                    <% if (a.getImage() != null && !a.getImage().isEmpty()) { %>
                        <img src="<%= ctx %>/media/<%= WebUtil.escape(a.getImage()) %>" alt=""
                             style="width: 40px; height: 40px; border-radius: 50%; object-fit: cover;">
                    <% } else { %>
                        <span class="muted">—</span>
                    <% } %>
                </td>
                <td><%= WebUtil.escape(a.getName()) %></td>
                <td><%= a.getCountry() == null ? "" : WebUtil.escape(a.getCountry()) %></td>
                <td class="actions">
                    <a class="btn btn-outline btn-small" href="<%= ctx %>/admin/artists?action=edit&id=<%= a.getId() %>">Sửa</a>
                    <form class="inline-form" method="post" action="<%= ctx %>/admin/artists"
                          onsubmit="return confirm('Xóa ca sĩ này?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= a.getId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Xóa</button>
                    </form>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } %>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>