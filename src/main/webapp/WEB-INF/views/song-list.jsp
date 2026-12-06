<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Bài hát"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Tất cả bài hát</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">B</span></h3>
    <ul>
        <li>Lấy <code>songs</code> (List&lt;Song&gt;) do <code>SongServlet</code> gửi sang.</li>
        <li>Hiện dạng thẻ giống <code>home.jsp</code> (class <code>grid</code>, <code>card</code>), bấm vào sang <code>/songs?id=...</code>.</li>
        <li>In dữ liệu luôn qua <code>WebUtil.escape(...)</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
