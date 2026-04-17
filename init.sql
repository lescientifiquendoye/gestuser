CREATE DATABASE IF NOT EXISTS gestuser CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gestuser;

CREATE TABLE IF NOT EXISTS users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

INSERT IGNORE INTO users (nom, prenom, login, password) VALUES
    ('Diop',   'Awa',     'awa',     'pass1'),
    ('Ndiaye', 'Moussa',  'moussa',  'pass2'),
    ('Ba',     'Fatou',   'fatou',   'pass3'),
    ('Fall',   'Ousmane', 'ousmane', 'pass4'),
    ('Sarr',   'Mariama', 'mariama', 'pass5');
