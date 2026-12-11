<%--
    Khung bình luận, được song-detail.jsp nhúng bằng jsp:include. Phụ trách: Khoa.
    Cần request attribute: song, comments (SongServlet đã đặt sẵn).
    Bấm "Sửa" sẽ mở /songs?id=...&editComment=<id>, khi đó bình luận đó hiện thành ô sửa.
--%>
<%@ page import="java.util.List, java.net.URLEncoder, java.text.SimpleDateFormat" %>
<%@ page import="com.music.model.Song, com.music.model.Comment, com.music.model.User, com.music.util.WebUtil" %>
<%
    String ctx = request.getContextPath();
    Song song = (Song) request.getAttribute("song");
    @SuppressWarnings("unchecked")
    List<Comment> comments = (List<Comment>) request.getAttribute("comments");
    User currentUser = (User) session.getAttribute("currentUser");
    int editId = WebUtil.parseInt(request.getParameter("editComment"), -1);
    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm dd/MM/yyyy");
%>
<% if (song != null && comments != null) { %>
<section class="comments" id="comments">
    <h2>Bình luận (<%= comments.size() %>)</h2>

    <% if (currentUser != null) { %>
        <form class="comment-form" method="post" action="<%= ctx %>/user/comments">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="songId" value="<%= song.getId() %>">
            <textarea name="content" rows="3" maxlength="1000" required placeholder="Viết bình luận..."></textarea>
            <button class="btn" type="submit">Gửi bình luận</button>
        </form>
    <% } else { %>
        <p>
            <a href="<%= ctx %>/login?next=<%= URLEncoder.encode("/songs?id=" + song.getId(), "UTF-8") %>">Đăng nhập</a>
            để bình luận.
        </p>
    <% } %>

    <% for (Comment c : comments) {
           boolean mine = currentUser != null && currentUser.getId() == c.getUserId();
           boolean canDelete = mine || (currentUser != null && currentUser.isAdmin());
    %>
        <div class="comment">
            <div class="comment-head">
                <strong><%= WebUtil.escape(c.getUsername()) %></strong>
                <span class="muted"><%= c.getCreatedAt() == null ? "" : timeFormat.format(c.getCreatedAt()) %></span>
            </div>

            <% if (mine && editId == c.getId()) { %>
                <form method="post" action="<%= ctx %>/user/comments">
                    <input type="hidden" name="action" value="edit">
                    <input type="hidden" name="id" value="<%= c.getId() %>">
                    <textarea name="content" rows="3" maxlength="1000" required><%= WebUtil.escape(c.getContent()) %></textarea>
                    <button class="btn btn-small" type="submit">Lưu</button>
                    <a class="btn btn-outline btn-small" href="<%= ctx %>/songs?id=<%= song.getId() %>#comments">Hủy</a>
                </form>
            <% } else { %>
                <p><%= WebUtil.escape(c.getContent()).replace("\n", "<br>") %></p>
                <div class="comment-actions">
                    <% if (mine) { %>
                        <a href="<%= ctx %>/songs?id=<%= song.getId() %>&editComment=<%= c.getId() %>#comments">Sửa</a>
                    <% } %>
                    <% if (canDelete) { %>
                        <form class="inline-form" method="post" action="<%= ctx %>/user/comments"
                              onsubmit="return confirm('Xóa bình luận này?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="id" value="<%= c.getId() %>">
                            <button class="link-button" type="submit">Xóa</button>
                        </form>
                    <% } %>
                </div>
            <% } %>
        </div>
    <% } %>
</section>
<% } %>