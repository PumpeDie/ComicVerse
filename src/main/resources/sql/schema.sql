-- src/main/resources/sql/schema.sql

-- Table des utilisateurs
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Index sur le nom d'utilisateur pour optimiser les recherches
CREATE INDEX IF NOT EXISTS idx_username ON users(username);