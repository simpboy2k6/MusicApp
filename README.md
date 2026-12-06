# MusicWeb – Website giới thiệu âm nhạc

Bài tập nhóm JSP-Servlet theo MVC · Tomcat 8.5 (XAMPP) hoặc Tomcat 9 · MySQL 8 · JDBC thuần

## Khung này có gì

**Đã chạy được ngay:**

- Trang chủ đọc danh sách bài hát từ CSDL.
- Đăng nhập, đăng xuất, phân quyền guest/user/admin bằng 3 Filter.
- Trang lỗi 403 (không có quyền) và 404 (không tìm thấy).
- **Quản lý thể loại** (thêm, sửa, xóa, báo lỗi trùng tên, chặn xóa thể loại đang có bài hát). Đây là **chức năng mẫu**, cả nhóm copy cách viết này cho phần của mình.

**Đã có sẵn nhưng còn trống:** mọi trang khác đều có đường dẫn, Servlet, JSP và hàm DAO rỗng. Mỗi file ghi rõ người phụ trách (A/B/C) và việc cần làm ở các dòng `TODO`. Trên web, các trang này hiện một khung "Trang đang làm".

Tài khoản mẫu:

| Tên đăng nhập | Mật khẩu | Quyền |
| --- | --- | --- |
| admin | admin123 | ADMIN |
| user1 | user123 | USER |

## Cài đặt lần đầu (mỗi thành viên tự làm)

Cần cài: **JDK 11 trở lên** (nên dùng 17), **Apache Tomcat 9.0.x**, **MySQL 8 + MySQL Workbench**, **Eclipse IDE for Enterprise Java and Web Developers**.

1. **Tạo CSDL.** Mở MySQL Workbench → File → Open SQL Script → chọn `database.sql` → bấm nút tia sét để chạy. Lưu ý: file này xóa và tạo lại CSDL `music_web`.
2. **Khai báo mật khẩu MySQL.** Vào `src/main/resources/`, copy `db.properties.example` thành `db.properties`, rồi sửa `db.user` và `db.password` cho đúng máy mình. Nếu MySQL dùng user `root` và không đặt mật khẩu thì bỏ qua bước này. File `db.properties` không được đưa lên Git, nên mỗi người giữ mật khẩu riêng của mình.
3. **Mở project trong Eclipse.** File → Import → Maven → Existing Maven Projects → chọn thư mục `MusicWeb` → Finish. Lần đầu Eclipse cần mạng để tải thư viện, mất vài phút.
4. **Thêm Tomcat 9** (bỏ qua nếu đã có). Window → Preferences → Server → Runtime Environments → Add → Apache Tomcat v9.0 → trỏ tới thư mục cài Tomcat.
5. **Chạy.** Chuột phải project → Run As → Run on Server → chọn Tomcat v9.0 → Finish. Mở <http://localhost:8080/MusicWeb/>.

**Dùng XAMPP (Tomcat 8.5 + MySQL có sẵn):**

1. Mở XAMPP Control Panel, bấm Start cho MySQL và Tomcat.
2. Vào <http://localhost/phpmyadmin> → tab Import → chọn `database.sql` → Import. MySQL của XAMPP mặc định là user `root`, không mật khẩu, nên không cần tạo `db.properties`.
3. Build: `mvn clean package` → chép `target/MusicWeb.war` vào `C:\xampp\tomcat\webapps`. Đợi khoảng 10 giây để Tomcat tự giải nén, rồi mở <http://localhost:8080/MusicWeb/>.
4. Mỗi lần sửa code: build lại và chép đè file `.war`. Bị 404 thì xem log tại `C:\xampp\tomcat\logs\localhost.<ngày>.log`.

**NetBeans:** File → Open Project → chọn thư mục `MusicWeb` (NetBeans tự nhận ra Maven). Sau đó chuột phải project → Properties → Run → chọn Server là Apache Tomcat 9 → Run.

**IntelliJ IDEA:** bản Ultimate chạy được Tomcat sẵn; bản Community phải cài plugin Smart Tomcat.

**Không dùng Maven?**

1. Tạo Dynamic Web Project (Dynamic web module 4.0, runtime Tomcat 9).
2. Chép 3 thư mục `src/main/java`, `src/main/resources`, `src/main/webapp` vào project.
3. Chuột phải `src/main/resources` → Build Path → Use as Source Folder.
4. Tải `mysql-connector-j-8.x.jar` bỏ vào `src/main/webapp/WEB-INF/lib`.
5. Đặt UTF-8: Window → Preferences → General → Workspace → Text file encoding → UTF-8.

## Cấu trúc và người phụ trách

```
MusicWeb/
├─ database.sql                      tạo CSDL + dữ liệu mẫu
├─ pom.xml                           khai báo thư viện (Maven)
└─ src/main/
   ├─ resources/db.properties        cấu hình kết nối MySQL của từng máy
   ├─ java/com/music/
   │  ├─ model/                      User, Song, Artist, Genre, Comment
   │  ├─ dao/                        DBConnection + mỗi bảng một DAO
   │  ├─ controller/                 Servlet cho người dùng
   │  ├─ controller/admin/           Servlet cho admin
   │  ├─ filter/                     EncodingFilter, AuthFilter, AdminFilter
   │  └─ util/                       WebUtil (escape, parseInt), AppConfig (thư mục upload)
   └─ webapp/
      ├─ assets/css/style.css
      └─ WEB-INF/
         ├─ web.xml                  khai báo Filter và trang lỗi
         └─ views/                   các trang JSP
```

| Người | File chính |
| --- | --- |
| A | `UserDAO`, `CommentDAO`, `LoginServlet`, `LogoutServlet`, `RegisterServlet`, `ProfileServlet`, `CommentServlet`, `AdminUserServlet`, 3 Filter, `web.xml`, `header.jsp`, `footer.jsp`, `comment-box.jsp`, `style.css` |
| B | `SongDAO`, `GenreDAO`, `HomeServlet`, `SongServlet`, `MediaServlet`, `AdminSongServlet`, `AdminGenreServlet`, `home.jsp`, `song-*.jsp`, `admin/song-*.jsp` |
| C | `ArtistDAO`, `FavoriteDAO`, `SongDAO.search`, `SongDAO.findByArtist`, `ArtistServlet`, `SearchServlet`, `FavoriteServlet`, `AdminArtistServlet`, `artist-*.jsp`, `search.jsp`, `favorites.jsp`, `favorite-button.jsp`, `admin/artist-*.jsp` |

## Viết một chức năng mới theo mẫu thể loại

1. **DAO:** copy cách viết của `GenreDAO`: mỗi hàm tự mở/đóng kết nối bằng try-with-resources, luôn dùng `PreparedStatement` với dấu `?`.
2. **Servlet:** copy `AdminGenreServlet`. GET dùng để hiện danh sách hoặc form; POST dùng để thêm, sửa, xóa. Lưu xong thì đặt thông báo rồi `sendRedirect`, bấm F5 sẽ không bị lưu trùng.
3. **JSP:** copy `admin/genre-list.jsp` và `admin/genre-form.jsp`.
4. **Luôn in dữ liệu qua** `<%= WebUtil.escape(...) %>` để tránh bị chèn mã HTML.

Một số quy ước:

- Servlet mới chỉ cần `@WebServlet("/duong-dan")`, không phải sửa `web.xml`.
- Project dùng Servlet 3.1 để chạy được cả Tomcat 8.5 lẫn Tomcat 9. Vì vậy Filter phải tự viết đủ `init` và `destroy` (để trống cũng được). Trong code Java chạy trong JSP (scriptlet), không dùng lambda `->` hay `var`, vì Tomcat 8.5 dịch JSP theo cú pháp Java 7.
- Trang cần đăng nhập thì đặt đường dẫn dưới `/user/...`, trang của admin đặt dưới `/admin/...`. Filter tự chặn, không phải kiểm tra lại trong Servlet.
- Sau dòng include header, trang có sẵn 2 biến `ctx` (đường dẫn gốc) và `currentUser` (null nếu chưa đăng nhập). Không khai báo biến trùng các tên `ctx`, `currentUser`, `titleAttr`, `pageTitle`, `flash`, `flashError`.
- Thông báo sau khi lưu: `req.getSession().setAttribute("flash", "...")` (màu xanh) hoặc `"flashError"` (màu đỏ), đặt trước khi redirect. Header tự hiện thông báo một lần rồi xóa.
- Mã lỗi MySQL hay gặp: `1062` là trùng giá trị UNIQUE, `1451` là xóa dòng đang được bảng khác tham chiếu.

## Làm việc với Git

1. A tạo repo GitHub (để private), đẩy khung này lên nhánh `main`, mời B và C vào repo.
2. Mỗi người clone repo về, rồi tạo nhánh riêng: `git checkout -b b-songs`.
3. Làm xong một chức năng: `git add .` → `git commit -m "Them CRUD bai hat"` → `git push -u origin b-songs` → tạo Pull Request vào `main`.
4. Trước khi làm tiếp, lấy code mới của cả nhóm: `git checkout main` → `git pull` → `git checkout b-songs` → `git merge main`.
5. Các file dùng chung (`header.jsp`, `footer.jsp`, `style.css`, `web.xml`) chỉ A sửa.

## Lỗi hay gặp

| Hiện tượng | Cách xử lý |
| --- | --- |
| "Không kết nối được CSDL" | Bật MySQL; kiểm tra user/password trong `db.properties`; chạy lại `database.sql` |
| Eclipse báo đỏ ở `pom.xml` hoặc không nhận `javax.servlet` | Chuột phải project → Maven → Update Project; kiểm tra project đã gắn Tomcat 9 |
| Import `jakarta.servlet` báo lỗi | Tomcat 9 dùng `javax.servlet`, sửa lại dòng import |
| Tiếng Việt bị lỗi font | Kiểm tra file đang lưu bằng UTF-8; CSDL tạo bằng `database.sql` (đã đặt sẵn `utf8mb4`) |
| Mở trang bị 404 | Kiểm tra `@WebServlet` và URL phải có `/MusicWeb/` phía trước. Cả web bị 404 thì nghĩa là ứng dụng không khởi động được: tìm dòng `SEVERE` trong log Tomcat |
