<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Quản lý bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Quản lý bài hát</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">B</span></h3>
    <ul>
        <li>Copy <code>admin/genre-list.jsp</code>, đổi sang bảng bài hát: tên bài, ca sĩ, thể loại, năm, nút Sửa/Xóa.</li>
        <li>Nút "+ Thêm bài hát" mở <code>/admin/songs?action=add</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
