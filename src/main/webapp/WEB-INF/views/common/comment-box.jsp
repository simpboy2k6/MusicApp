<%-- Khung bình luận, được song-detail.jsp nhúng bằng jsp:include. Phụ trách: A. --%>
<section class="todo" style="margin-top: 16px;">
    <h3>Bình luận <span class="owner">A</span></h3>
    <ul>
        <li>Hiện danh sách <code>comments</code> (SongServlet lấy bằng <code>CommentDAO.findBySong</code>).</li>
        <li>Đã đăng nhập: form viết bình luận POST <code>/user/comments</code>; nút Sửa/Xóa chỉ hiện với bình luận của mình (admin xóa được mọi bình luận).</li>
        <li>Chưa đăng nhập: hiện link "Đăng nhập để bình luận".</li>
    </ul>
</section>
