-- src/main/resources/sql/schema.sql

-- Table des utilisateurs
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    created_at TEXT NOT NULL
);

-- Table des bibliothèques utilisateur (relation user-comics)
CREATE TABLE IF NOT EXISTS user_libraries (
    user_id INTEGER NOT NULL,
    FOREIGN KEY(user_id) REFERENCES users(id)
    user_name TEXT NOT NULL,

    comic_title TEXT NOT NULL,         -- infos utilisées pour comicInfoUI
    comic_image_url TEXT NOT NULL,
    comic_aliases TEXT NOT NULL,
    comic_detail_url TEXT NOT NULL,
    comic_character_credits TEXT NOT NULL,
    comic_publication_date TEXT NOT NULL,
    comic_deck TEXT NOT NULL,
    
    
);

-- Table des favoris
CREATE TABLE IF NOT EXISTS favorites (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    created_at TEXT NOT NULL,
    user_id INTEGER NOT NULL,
    library_id INTEGER NOT NULL,
    FOREIGN KEY(user_id) REFERENCES users(id),
    FOREIGN KEY(library_id) REFERENCES libraries(id)
);

-- Index sur le nom d'utilisateur pour optimiser les recherches
CREATE INDEX IF NOT EXISTS idx_username ON users(username);