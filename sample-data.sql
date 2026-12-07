-- =========================================================
--  MusicWeb - Du lieu mau de demo (phu trach: Hao)
--  6 ca si, 16 bai hat, dung du 5 the loai Pop, Ballad, Rap, Rock, Indie.
--
--  Cach chay: chay database.sql truoc, sau do chay file nay
--  (MySQL Workbench: File > Open SQL Script; phpMyAdmin: tab Import).
--  File nay chi THEM du lieu, khong xoa CSDL; rieng ca si/bai hat "mau" cua khung se bi xoa.
--  Ca si va the loai duoc tim theo ten, nen khong phu thuoc vao id.
--
--  File nhac va anh bia KHONG nam trong file nay: vao trang Quan ly bai hat,
--  bam "Sua" tung bai roi chon file (nen dung doan nhac ngan, moi file duoi 20 MB).
-- =========================================================
SET NAMES utf8mb4;
USE music_web;

-- Bo du lieu "mau" cua khung project
DELETE FROM songs WHERE title LIKE 'Bài hát mẫu%';
DELETE FROM artists WHERE name LIKE 'Nghệ sĩ mẫu%';

INSERT INTO artists (name, country, bio) VALUES
  ('Sơn Tùng M-TP', 'Việt Nam', 'Ca sĩ, nhạc sĩ nhạc pop, tự sáng tác phần lớn các bài hát của mình.'),
  ('Đen Vâu', 'Việt Nam', 'Rapper với lời rap mộc mạc, kể chuyện đời thường.'),
  ('Vũ.', 'Việt Nam', 'Ca sĩ, nhạc sĩ dòng nhạc indie với giai điệu nhẹ nhàng, tự sự.'),
  ('Adele', 'Anh', 'Ca sĩ, nhạc sĩ nổi tiếng với giọng hát nội lực và các bản ballad.'),
  ('Ed Sheeran', 'Anh', 'Ca sĩ, nhạc sĩ pop, thường biểu diễn cùng cây đàn guitar.'),
  ('Imagine Dragons', 'Mỹ', 'Ban nhạc pop rock thành lập tại Las Vegas.');

-- Lay id cua ca si va the loai theo ten
SET @tung    = (SELECT id FROM artists WHERE name = 'Sơn Tùng M-TP' ORDER BY id DESC LIMIT 1);
SET @den     = (SELECT id FROM artists WHERE name = 'Đen Vâu' ORDER BY id DESC LIMIT 1);
SET @vu      = (SELECT id FROM artists WHERE name = 'Vũ.' ORDER BY id DESC LIMIT 1);
SET @adele   = (SELECT id FROM artists WHERE name = 'Adele' ORDER BY id DESC LIMIT 1);
SET @ed      = (SELECT id FROM artists WHERE name = 'Ed Sheeran' ORDER BY id DESC LIMIT 1);
SET @dragons = (SELECT id FROM artists WHERE name = 'Imagine Dragons' ORDER BY id DESC LIMIT 1);

SET @pop    = (SELECT id FROM genres WHERE name = 'Pop');
SET @ballad = (SELECT id FROM genres WHERE name = 'Ballad');
SET @rap    = (SELECT id FROM genres WHERE name = 'Rap');
SET @rock   = (SELECT id FROM genres WHERE name = 'Rock');
SET @indie  = (SELECT id FROM genres WHERE name = 'Indie');

INSERT INTO songs (title, artist_id, genre_id, release_year, description) VALUES
  ('Lạc Trôi', @tung, @pop, 2017, 'Ca khúc pop pha chất liệu dân gian, MV mang màu sắc cổ trang.'),
  ('Nơi Này Có Anh', @tung, @pop, 2017, 'Bản tình ca nhẹ nhàng ra mắt dịp Valentine.'),
  ('Hãy Trao Cho Anh', @tung, @pop, 2019, 'Ca khúc sôi động, có phần góp giọng của Snoop Dogg.'),
  ('Chúng Ta Của Hiện Tại', @tung, @ballad, 2020, 'Bản ballad về một mối tình đã qua.'),
  ('Bài Này Chill Phết', @den, @rap, 2019, 'Bài rap thư giãn, kết hợp cùng ca sĩ MIN.'),
  ('Lối Nhỏ', @den, @rap, 2019, 'Bài rap nhẹ nhàng về những điều giản dị.'),
  ('Đi Về Nhà', @den, @rap, 2020, 'Bài hát về Tết và mong muốn trở về bên gia đình, kết hợp cùng JustaTee.'),
  ('Bước Qua Nhau', @vu, @indie, 2021, 'Ca khúc indie về sự chia xa của hai người từng yêu nhau.'),
  ('Rolling in the Deep', @adele, @pop, 2010, 'Ca khúc mở đầu album 21.'),
  ('Someone Like You', @adele, @ballad, 2011, 'Bản ballad piano về một cuộc chia tay.'),
  ('Hello', @adele, @ballad, 2015, 'Ca khúc mở đầu album 25.'),
  ('Photograph', @ed, @ballad, 2014, 'Bản tình ca về những kỷ niệm được lưu giữ qua ảnh chụp.'),
  ('Shape of You', @ed, @pop, 2017, 'Ca khúc pop với nhịp điệu nhiệt đới.'),
  ('Perfect', @ed, @ballad, 2017, 'Bản tình ca thường được chọn cho đám cưới.'),
  ('Radioactive', @dragons, @rock, 2012, 'Ca khúc rock với tiếng trống mạnh mẽ.'),
  ('Believer', @dragons, @rock, 2017, 'Ca khúc rock về việc biến nỗi đau thành sức mạnh.');
