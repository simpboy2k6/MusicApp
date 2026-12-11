# Dữ liệu demo cho MusicWeb

Thư mục này có sẵn **10 bài hát có file nhạc và ảnh bìa**, của **9 ca sĩ / nghệ sĩ**, để demo đủ các chức năng: nghe nhạc, xem ca sĩ, tìm kiếm theo tên bài, tên ca sĩ và thể loại.

| Thư mục / file | Nội dung |
| --- | --- |
| `nhac/` | 10 file `.mp3` (192 kbps) |
| `anh/` | 10 ảnh bìa bài hát (`demo-cover-*.jpg`) và 9 ảnh ca sĩ (`demo-artist-*.jpg`) |
| `demo-data.sql` | Thêm 9 ca sĩ, 10 bài hát, các thể loại Jazz / Cổ điển / Điện tử và 3 bình luận mẫu |
| `cai-dat-demo.bat` | Chép nhạc và ảnh vào thư mục upload, rồi nạp `demo-data.sql` |

## Cài đặt (làm một lần trên máy dùng để demo)

1. Bật **MySQL** trong XAMPP. CSDL `music_web` phải có sẵn (đã chạy `database.sql`).
2. Bấm đúp **`cai-dat-demo.bat`**. File này:
   - chép `nhac/*.mp3` và `anh/*.jpg` vào `C:\Users\<tên máy>\music-uploads` (thư mục web đọc file nhạc);
   - chạy `demo-data.sql` bằng `C:\xampp\mysql\bin\mysql.exe` với tài khoản `root` không mật khẩu.
3. Mở <http://localhost:8080/MusicWeb>: trang chủ hiện các bài mới, bấm vào bài nào cũng nghe được.

Nếu bước nạp SQL báo lỗi (root có mật khẩu, MySQL không phải của XAMPP…), hãy mở phpMyAdmin → chọn CSDL `music_web` → tab **Import** → chọn `demo-data.sql`. Phần chép file nhạc vẫn đã xong.

Chạy lại `demo-data.sql` bao nhiêu lần cũng được: bản demo cũ bị xóa rồi thêm lại, các bài hát khác giữ nguyên.

## Gợi ý khi demo

- **Tìm kiếm:** gõ `Kevin` ra 2 bài; lọc thể loại **Jazz** ra 3 bài, **Cổ điển** ra 5 bài.
- **Ca sĩ:** trang Kevin MacLeod có 2 bài hát.
- **Bình luận:** đã có sẵn bình luận mẫu ở *Let's Go Fishin'*, *Maple Leaf Rag* và *Vibe Ace*.
- **Upload:** để demo chức năng upload của admin, thêm một bài mới và chọn file bất kỳ trong `nhac/`.

## Nguồn nhạc và giấy phép

Tất cả đều được phép dùng cho mục đích học tập, phi thương mại. Các giấy phép CC BY yêu cầu ghi nguồn, nên phần mô tả của mỗi bài trên web đã có dòng nguồn và giấy phép.

| Bài hát | Nghệ sĩ | Giấy phép | Nguồn |
| --- | --- | --- | --- |
| Vibe Ace | Kevin MacLeod | CC BY 4.0 | Free Music Archive / incompetech.com |
| Dance of the Sugar Plum Fairy | P.I. Tchaikovsky, phối khí Kevin MacLeod | CC BY 4.0 | Free Music Archive / incompetech.com |
| Let's Go Fishin' | Karissa Hobbs | CC BY-NC-SA 4.0 | Free Music Archive (album *Age of Flowers*) |
| Pistachio Ice Cream Ragtime | Lena Orsa | CC BY-NC 4.0 | freesound.org/people/lena_orsa/sounds/442789 |
| Sweet Waltz | Setuniman | CC BY-NC 4.0 | freesound.org/people/Setuniman/sounds/147793 |
| Hungarian Dance No. 5 (trích đoạn) | Johannes Brahms, US Army Strings | Phạm vi công cộng | Musopen |
| Jesu, geh voran (trích đoạn) | Adam Drese; thu âm từ bộ dữ liệu ChoraleBricks | CC BY 4.0 | AudioLabs Erlangen |
| Maple Leaf Rag | Scott Joplin | Phạm vi công cộng | Bản piano dựng từ bản nhạc gốc (kho music21) |
| Prelude in C major, BWV 846 | Johann Sebastian Bach | Phạm vi công cộng | Bản piano dựng từ bản nhạc gốc (kho music21) |
| Lascia ch'io pianga (không lời) | George Frideric Handel | Phạm vi công cộng | Bản violin + piano dựng từ bản nhạc gốc (kho music21) |

7 bản thu đầu lấy từ kho âm thanh mẫu của thư viện librosa (github.com/librosa/data). File đã được chuyển sang MP3 và chỉnh âm lượng cho đều nhau. Ảnh bìa và ảnh ca sĩ được vẽ riêng cho dự án, không dùng ảnh chụp.
