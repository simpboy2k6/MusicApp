<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Tìm kiếm"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Tìm kiếm</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">C</span></h3>
    <ul>
        <li>Form GET tới <code>/search</code>: ô <code>q</code> (tên bài hoặc tên ca sĩ) và ô chọn <code>genre</code> (giá trị 0 = mọi thể loại).</li>
        <li>Giữ lại giá trị đã nhập sau khi tìm; ô chọn thể loại lấy từ <code>genres</code>.</li>
        <li>Hiện kết quả <code>songs</code> dạng thẻ; không có kết quả thì hiện "Không tìm thấy bài hát nào".</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
