-- Script per la creazione del database Rubrica
-- Questo file contiene tutte le istruzioni necessarie per la configurazione iniziale.

-- 1. Creazione del database
CREATE DATABASE IF NOT EXISTS rubrica;
USE rubrica;

-- 2. Creazione della tabella 'persone'
-- Questa tabella memorizza i contatti della rubrica.
CREATE TABLE IF NOT EXISTS persone (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    indirizzo VARCHAR(255),
    telefono VARCHAR(20),
    eta INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;