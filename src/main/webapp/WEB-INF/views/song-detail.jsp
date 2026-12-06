<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Chi tiết bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Chi tiết bài hát</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">B</span></h3>
    <ul>
        <li>Lấy <code>song</code> do <code>SongServlet</code> gửi sang; không có thì Servlet trả 404.</li>
        <li>Hiện tên bài, ca sĩ (link sang <code>/artists?id=...</code>), thể loại, năm, mô tả, ảnh bìa.</li>
        <li>Phát nhạc: <code>&lt;audio controls src="&lt;%= ctx %&gt;/media/tên-file.mp3"&gt;&lt;/audio&gt;</code>.</li>
        <li>Hai khung bên dưới là của A và C, B chỉ giữ nguyên 2 dòng <code>jsp:include</code>.</li>
    </ul>
</div>

<%-- Nút yêu thích: C viết --%>
<jsp:include page="/WEB-INF/views/common/favorite-button.jsp" />

<%-- Khung bình luận: A viết --%>
<jsp:include page="/WEB-INF/views/common/comment-box.jsp" />

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
