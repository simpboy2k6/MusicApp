<%-- Mở http://localhost:8080/MusicWeb/ thì chuyển sang trang chủ /home --%>
<% response.sendRedirect(request.getContextPath() + "/home"); %>
