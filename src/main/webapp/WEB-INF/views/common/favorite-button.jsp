<%-- Nút thích / bỏ thích, được song-detail.jsp nhúng bằng jsp:include. Phụ trách: C. --%>
<section class="todo" style="margin-top: 16px;">
    <h3>Nút yêu thích <span class="owner">C</span></h3>
    <ul>
        <li>Đã đăng nhập: form POST <code>/user/favorites</code> với <code>action=add</code> hoặc <code>remove</code> và <code>songId</code>.</li>
        <li>Đổi chữ "Thích" / "Bỏ thích" theo <code>isFavorite</code> (SongServlet lấy bằng <code>FavoriteDAO.isFavorite</code>).</li>
        <li>Chưa đăng nhập: ẩn nút hoặc hiện link đăng nhập.</li>
    </ul>
</section>
