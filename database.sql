-- =========================================================
--  MusicWeb - Website gioi thieu am nhac
--  Chay toan bo file nay trong MySQL Workbench (hoac mysql CLI)
--  De lam lai tu dau: chay ca dong DROP ben duoi.
-- =========================================================
DROP DATABASE IF EXISTS music_web;
CREATE DATABASE music_web CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE music_web;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  full_name VARCHAR(100),
  email VARCHAR(100),
  role ENUM('USER','ADMIN') NOT NULL DEFAULT 'USER',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE genres (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE artists (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  country VARCHAR(50),
  bio TEXT,
  image VARCHAR(255)
);

CREATE TABLE songs (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  artist_id INT NOT NULL,
  genre_id INT NOT NULL,
  release_year INT,
  description TEXT,
  audio_file VARCHAR(255),
  cover_image VARCHAR(255),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (artist_id) REFERENCES artists(id),
  FOREIGN KEY (genre_id) REFERENCES genres(id)
);

CREATE TABLE favorites (
  user_id INT NOT NULL,
  song_id INT NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (user_id, song_id),
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (song_id) REFERENCES songs(id) ON DELETE CASCADE
);

CREATE TABLE comments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  song_id INT NOT NULL,
  content TEXT NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (song_id) REFERENCES songs(id) ON DELETE CASCADE
);

-- ---------------------------------------------------------
--  Du lieu mau (ban co ban luu mat khau dang thuong)
-- ---------------------------------------------------------
INSERT INTO users (username, password, full_name, email, role) VALUES
  ('admin', 'admin123', 'Quản trị viên', 'admin@musicweb.local', 'ADMIN'),
  ('user1', 'user123', 'Người dùng thử', 'user1@musicweb.local', 'USER');

INSERT INTO genres (name) VALUES ('Pop'), ('Ballad'), ('Rap'), ('Rock'), ('Indie');

-- Ca si va bai hat mau de trang chu co du lieu.
-- Ca nhom thay bang du lieu that (it nhat 5 ca si, 15 bai hat).
INSERT INTO artists (name, country, bio) VALUES
  ('Nghệ sĩ mẫu 1', 'Việt Nam', 'Tiểu sử mẫu, thay bằng nội dung thật.'),
  ('Nghệ sĩ mẫu 2', 'Hàn Quốc', 'Tiểu sử mẫu, thay bằng nội dung thật.');

INSERT INTO songs (title, artist_id, genre_id, release_year, description) VALUES
  ('Bài hát mẫu một', 1, 2, 2024, 'Mô tả mẫu.'),
  ('Bài hát mẫu hai', 1, 1, 2025, 'Mô tả mẫu.'),
  ('Bài hát mẫu ba', 2, 3, 2023, 'Mô tả mẫu.');
