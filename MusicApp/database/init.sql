-- =========================================== 
-- Create and select the database
-- ===========================================

CREATE DATABASE IF NOT EXISTS music_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE music_db;

-- ===========================================
-- Create artist table
-- ===========================================

CREATE TABLE IF NOT EXISTS artist (
    artist_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    founded INT NOT NULL,
    PRIMARY KEY (artist_id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- ===========================================
-- Create album table
-- ===========================================

CREATE TABLE IF NOT EXISTS album (
    album_id INT NOT NULL AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    artist_id INT NOT NULL,
    genre VARCHAR(50) NOT NULL,
    label VARCHAR(100) NOT NULL,
    track_count INT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    PRIMARY KEY (album_id),
    KEY fk_album_artist (artist_id),
    CONSTRAINT fk_album_artist
        FOREIGN KEY (artist_id)
        REFERENCES artist (artist_id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;
