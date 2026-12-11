-- =========================================================
--  MusicWeb - Du lieu DEMO: 9 ca si / nghe si, 10 bai hat CO FILE NHAC va anh bia.
--
--  Can chay truoc: database.sql (tao CSDL). sample-data.sql thi tuy chon.
--  File nay chi THEM du lieu, chay lai nhieu lan van duoc
--  (lan sau se xoa ban demo cu roi them lai, cac bai hat khac giu nguyen).
--
--  File nhac (thu muc nhac/) va anh (thu muc anh/) phai nam trong
--  thu muc upload cua web: C:\Users\<ten may>\music-uploads
--  -> cai-dat-demo.bat lam ca 2 viec: chep file + chay file SQL nay.
--
--  Nguon nhac va giay phep: xem README.md trong cung thu muc.
-- =========================================================
SET NAMES utf8mb4;
SET SQL_SAFE_UPDATES = 0;
USE music_web;

-- Xoa ban demo cu (neu da chay file nay truoc do)
DELETE FROM songs WHERE audio_file LIKE 'demo-%';
DELETE FROM artists WHERE image LIKE 'demo-artist-%' AND id NOT IN (SELECT artist_id FROM songs);

-- (Tuy chon) Muon luc demo bai nao cung phat duoc thi bo dau "-- " o dong duoi
-- de xoa cac bai hat CHUA CO file nhac (16 bai cua sample-data.sql):
-- DELETE FROM songs WHERE audio_file IS NULL;

-- The loai moi (da co thi bo qua)
INSERT IGNORE INTO genres (name) VALUES ('Indie'), ('Jazz'), ('Cổ điển'), ('Điện tử');

INSERT INTO artists (name, country, bio, image) VALUES
  ('Kevin MacLeod', 'Mỹ',
   'Nhà soạn nhạc người Mỹ, nổi tiếng với kho nhạc miễn phí bản quyền incompetech.com. Nhạc của ông được dùng rất nhiều trong phim, video và trò chơi.',
   'demo-artist-kevin-macleod.jpg'),
  ('Karissa Hobbs', NULL,
   'Nghệ sĩ dòng pop/folk, có album Age of Flowers phát hành miễn phí trên Free Music Archive.',
   'demo-artist-karissa-hobbs.jpg'),
  ('Lena Orsa', NULL,
   'Tác giả các bản nhạc piano vui tươi, chia sẻ trên thư viện âm thanh Freesound.',
   'demo-artist-lena-orsa.jpg'),
  ('Setuniman', NULL,
   'Nghệ sĩ làm nhạc bằng synth, chia sẻ nhiều bản nhạc ngắn trên thư viện âm thanh Freesound.',
   'demo-artist-setuniman.jpg'),
  ('US Army Strings', 'Mỹ',
   'Dàn nhạc dây thuộc Ban nhạc Quân đội Mỹ (The U.S. Army Band "Pershing''s Own"), chuyên trình diễn nhạc cổ điển.',
   'demo-artist-us-army-strings.jpg'),
  ('Adam Drese', 'Đức',
   'Nhà soạn nhạc người Đức thế kỷ 17, tác giả nhiều giai điệu thánh ca vẫn được hát đến ngày nay.',
   'demo-artist-adam-drese.jpg'),
  ('Scott Joplin', 'Mỹ',
   'Nhà soạn nhạc, nghệ sĩ piano người Mỹ, được mệnh danh là "Vua nhạc ragtime".',
   'demo-artist-scott-joplin.jpg'),
  ('Johann Sebastian Bach', 'Đức',
   'Nhà soạn nhạc người Đức thời Baroque (1685–1750), một trong những nhà soạn nhạc lớn nhất của âm nhạc phương Tây.',
   'demo-artist-bach.jpg'),
  ('George Frideric Handel', 'Anh',
   'Nhà soạn nhạc thời Baroque (1685–1759), sinh ở Đức và sống phần lớn sự nghiệp tại Anh; nổi tiếng với các vở opera và bản oratorio Messiah.',
   'demo-artist-handel.jpg');

-- Lay id theo ten file anh (chi ban demo moi co), khong phu thuoc vao id
SET @kevin   = (SELECT id FROM artists WHERE image = 'demo-artist-kevin-macleod.jpg' ORDER BY id DESC LIMIT 1);
SET @karissa = (SELECT id FROM artists WHERE image = 'demo-artist-karissa-hobbs.jpg' ORDER BY id DESC LIMIT 1);
SET @lena    = (SELECT id FROM artists WHERE image = 'demo-artist-lena-orsa.jpg' ORDER BY id DESC LIMIT 1);
SET @setu    = (SELECT id FROM artists WHERE image = 'demo-artist-setuniman.jpg' ORDER BY id DESC LIMIT 1);
SET @army    = (SELECT id FROM artists WHERE image = 'demo-artist-us-army-strings.jpg' ORDER BY id DESC LIMIT 1);
SET @drese   = (SELECT id FROM artists WHERE image = 'demo-artist-adam-drese.jpg' ORDER BY id DESC LIMIT 1);
SET @joplin  = (SELECT id FROM artists WHERE image = 'demo-artist-scott-joplin.jpg' ORDER BY id DESC LIMIT 1);
SET @bach    = (SELECT id FROM artists WHERE image = 'demo-artist-bach.jpg' ORDER BY id DESC LIMIT 1);
SET @handel  = (SELECT id FROM artists WHERE image = 'demo-artist-handel.jpg' ORDER BY id DESC LIMIT 1);

SET @indie   = (SELECT id FROM genres WHERE name = 'Indie');
SET @jazz    = (SELECT id FROM genres WHERE name = 'Jazz');
SET @codien  = (SELECT id FROM genres WHERE name = 'Cổ điển');
SET @dientu  = (SELECT id FROM genres WHERE name = 'Điện tử');

-- Bai them sau hien truoc o trang chu (trang chu lay 8 bai moi nhat)
INSERT INTO songs (title, artist_id, genre_id, release_year, description, audio_file, cover_image) VALUES
  ('Jesu, geh voran', @drese, @codien, NULL,
   'Thánh ca Đức với giai điệu của Adam Drese, do nhóm kèn (saxophone alto, clarinet, trumpet) thể hiện, thêm piano và dàn dây tổng hợp.\nNguồn: bộ dữ liệu ChoraleBricks (AudioLabs Erlangen) · Giấy phép CC BY 4.0.',
   'demo-adam-drese-jesu-geh-voran.mp3', 'demo-cover-jesu-geh-voran.jpg'),
  ('Sweet Waltz', @setu, @dientu, NULL,
   'Điệu valse nhẹ nhàng làm bằng synth: hai câu nhạc giọng trưởng xen kẽ nhau, thêm dần tiếng sáo và organ.\nNguồn: Freesound · Giấy phép CC BY-NC 4.0.',
   'demo-setuniman-sweet-waltz.mp3', 'demo-cover-sweet-waltz.jpg'),
  ('Lascia ch''io pianga', @handel, @codien, NULL,
   'Aria nổi tiếng trong vở opera Rinaldo (1711). Bản trên web là bản không lời (violin và piano) dựng từ bản nhạc gốc, dài khoảng 2 phút rưỡi.\nNguồn bản nhạc: kho music21 · Tác phẩm thuộc phạm vi công cộng.',
   'demo-handel-lascia-chio-pianga.mp3', 'demo-cover-lascia-chio-pianga.jpg'),
  ('Prelude in C major, BWV 846', @bach, @codien, NULL,
   'Khúc dạo đầu mở đầu tập 1 của bộ The Well-Tempered Clavier (Bình quân luật), hoàn thành năm 1722. Bản trên web là bản piano dựng từ bản nhạc gốc.\nNguồn bản nhạc: kho music21 · Tác phẩm thuộc phạm vi công cộng.',
   'demo-bach-prelude-c-bwv846.mp3', 'demo-cover-bach-prelude-c.jpg'),
  ('Hungarian Dance No. 5', @army, @codien, NULL,
   'Trích đoạn Vũ khúc Hungary số 5 (giọng Fa thăng thứ) của Johannes Brahms (xuất bản năm 1869), phối cho dàn dây.\nNguồn: Musopen · Bản thu thuộc phạm vi công cộng.',
   'demo-us-army-strings-hungarian-dance-5.mp3', 'demo-cover-hungarian-dance-5.jpg'),
  ('Pistachio Ice Cream Ragtime', @lena, @jazz, NULL,
   'Bản piano ragtime vui tươi, rộn ràng.\nNguồn: Freesound · Giấy phép CC BY-NC 4.0.',
   'demo-lena-orsa-pistachio-ragtime.mp3', 'demo-cover-pistachio-ragtime.jpg'),
  ('Dance of the Sugar Plum Fairy', @kevin, @codien, NULL,
   'Trích từ vở ballet Kẹp hạt dẻ (The Nutcracker) của P.I. Tchaikovsky, được Kevin MacLeod phối lại với dàn nhạc, đàn celesta và tiếng bass mạnh hơn.\nNguồn: Free Music Archive · Giấy phép CC BY 4.0.',
   'demo-kevin-macleod-sugar-plum-fairy.mp3', 'demo-cover-sugar-plum-fairy.jpg'),
  ('Vibe Ace', @kevin, @jazz, NULL,
   'Bản nhạc không lời mở đầu bằng synth rồi chuyển dần sang nhạc cụ mộc: vibraphone, bass và trống.\nNguồn: Free Music Archive · Giấy phép CC BY 4.0.',
   'demo-kevin-macleod-vibe-ace.mp3', 'demo-cover-vibe-ace.jpg'),
  ('Maple Leaf Rag', @joplin, @jazz, NULL,
   'Bản ragtime nổi tiếng nhất của Scott Joplin, xuất bản năm 1899. Bản trên web là bản piano dựng từ bản nhạc gốc.\nNguồn bản nhạc: kho music21 · Tác phẩm thuộc phạm vi công cộng.',
   'demo-scott-joplin-maple-leaf-rag.mp3', 'demo-cover-maple-leaf-rag.jpg'),
  ('Let''s Go Fishin''', @karissa, @indie, NULL,
   'Ca khúc pop/folk có lời, giai điệu mộc mạc và vui tươi, nằm trong album Age of Flowers.\nNguồn: Free Music Archive · Giấy phép CC BY-NC-SA 4.0.',
   'demo-karissa-hobbs-lets-go-fishin.mp3', 'demo-cover-lets-go-fishin.jpg');

-- Vai binh luan mau de trang chi tiet co noi dung (chi them neu co tai khoan user1 / admin)
INSERT INTO comments (user_id, song_id, content)
  SELECT u.id, s.id, 'Giai điệu vui tai quá, nghe là muốn đi câu cá ngay!'
  FROM users u, songs s WHERE u.username = 'user1' AND s.audio_file = 'demo-karissa-hobbs-lets-go-fishin.mp3';
INSERT INTO comments (user_id, song_id, content)
  SELECT u.id, s.id, 'Bản ragtime kinh điển, nghe hoài không chán.'
  FROM users u, songs s WHERE u.username = 'user1' AND s.audio_file = 'demo-scott-joplin-maple-leaf-rag.mp3';
INSERT INTO comments (user_id, song_id, content)
  SELECT u.id, s.id, 'Đã thêm file nhạc và ảnh bìa cho bài này.'
  FROM users u, songs s WHERE u.username = 'admin' AND s.audio_file = 'demo-kevin-macleod-vibe-ace.mp3';
