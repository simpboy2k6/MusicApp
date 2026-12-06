<%@ page contentType="text/html; charset=UTF-8" %>
<% request.setAttribute("pageTitle", "Ca sĩ"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<h1>Ca sĩ</h1>
<div class="todo">
    <h3>Trang đang làm <span class="owner">C</span></h3>
    <ul>
        <li>Lấy <code>artists</code> (List&lt;Artist&gt;) do <code>ArtistServlet</code> gửi sang.</li>
        <li>Hiện ảnh, tên, quốc gia; bấm vào sang <code>/artists?id=...</code>.</li>
    </ul>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
