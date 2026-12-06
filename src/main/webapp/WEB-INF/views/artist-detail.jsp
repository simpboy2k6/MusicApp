<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Chi tiết ca sĩ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Chi tiết ca sĩ</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">C</span></h3>
    <ul>
        <li>Lấy <code>artist</code> và <code>songs</code> (bài hát của ca sĩ, dùng <code>SongDAO.findByArtist</code>).</li>
        <li>Hiện ảnh, tên, quốc gia, tiểu sử; bên dưới là danh sách bài hát dạng thẻ như trang chủ.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
