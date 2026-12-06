<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Quản lý ca sĩ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Quản lý ca sĩ</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">C</span></h3>
    <ul>
        <li>Copy <code>admin/genre-list.jsp</code>, đổi sang bảng ca sĩ: tên, quốc gia, nút Sửa/Xóa.</li>
        <li>Nút "+ Thêm ca sĩ" mở <code>/admin/artists?action=add</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
