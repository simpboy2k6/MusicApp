<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Thêm / sửa bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Thêm / sửa bài hát</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">B</span></h3>
    <ul>
        <li>Copy <code>admin/genre-form.jsp</code>. Ô: tên bài, ô chọn ca sĩ (<code>artists</code>), ô chọn thể loại (<code>genres</code>), năm, mô tả.</li>
        <li>Tuần 2 thêm ô chọn file nhạc và ảnh bìa; khi đó form cần <code>enctype="multipart/form-data"</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
