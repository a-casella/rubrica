-- Script per la creazione del database Rubrica
-- Questo file contiene tutte le istruzioni necessarie per la configurazione iniziale.

-- 1. Creazione del database
CREATE DATABASE IF NOT EXISTS rubrica;
USE rubrica;

-- 2. Creazione della tabella 'utenti'
-- Questa tabella memorizza le credenziali degli utenti per il login.
CREATE TABLE IF NOT EXISTS utenti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. Creazione della tabella 'persone'
-- Questa tabella memorizza i contatti della rubrica, associati a un utente.
CREATE TABLE IF NOT EXISTS persone (
    id INT AUTO_INCREMENT PRIMARY KEY,
    utente_id INT NOT NULL,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    indirizzo VARCHAR(255),
    telefono VARCHAR(20),
    eta INT,
    CONSTRAINT fk_utente_persona FOREIGN KEY (utente_id) REFERENCES utenti(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
