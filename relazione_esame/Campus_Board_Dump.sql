-- Campus Board. Schema e dati dimostrativi per MySQL 8.
-- Dump di prova. L'importazione ricrea il database campusquestdb.

DROP DATABASE IF EXISTS campusquestdb;
CREATE DATABASE campusquestdb CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER IF NOT EXISTS 'campusquest'@'localhost' IDENTIFIED BY 'campusquest!';
GRANT ALL PRIVILEGES ON campusquestdb.* TO 'campusquest'@'localhost';
FLUSH PRIVILEGES;

USE campusquestdb;

CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(80) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  matricola VARCHAR(20) UNIQUE,
  role ENUM('STUDENT', 'ADMIN') NOT NULL DEFAULT 'STUDENT',
  points INT NOT NULL DEFAULT 0
);

CREATE TABLE campus_events (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(120) NOT NULL,
  description VARCHAR(1500) NOT NULL,
  category VARCHAR(60) NOT NULL,
  city VARCHAR(80) NOT NULL,
  event_date DATETIME NOT NULL,
  capacity INT NOT NULL,
  active BOOLEAN NOT NULL DEFAULT TRUE,
  CHECK (capacity > 0)
);

CREATE TABLE enrollments (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL,
  event_id BIGINT NOT NULL,
  status ENUM('ACTIVE', 'CANCELLED') NOT NULL DEFAULT 'ACTIVE',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_user_event (user_id, event_id),
  CONSTRAINT fk_enrollment_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_enrollment_event FOREIGN KEY (event_id) REFERENCES campus_events(id) ON DELETE CASCADE
);

CREATE TABLE badges (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  code VARCHAR(40) NOT NULL UNIQUE,
  name VARCHAR(80) NOT NULL,
  description VARCHAR(255) NOT NULL,
  required_points INT NOT NULL
);

CREATE TABLE user_badges (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL,
  badge_id BIGINT NOT NULL,
  awarded_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_user_badge (user_id, badge_id),
  CONSTRAINT fk_user_badge_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT fk_user_badge_badge FOREIGN KEY (badge_id) REFERENCES badges(id) ON DELETE CASCADE
);

CREATE INDEX idx_events_date ON campus_events(event_date);
CREATE INDEX idx_enrollments_event_status ON enrollments(event_id, status);

USE campusquestdb;

INSERT INTO users(name, email, matricola, role, points) VALUES
('Anna Rossi', 'anna.rossi@unife.it', '100001', 'STUDENT', 20),
('Luca Bianchi', 'luca.bianchi@unife.it', '100002', 'STUDENT', 10),
('Admin CampusQuest', 'admin@unife.it', NULL, 'ADMIN', 0);

INSERT INTO badges(code, name, description, required_points) VALUES
('FIRST_STEP', 'Primo passo', 'Hai partecipato al tuo primo evento.', 10),
('EXPLORER', 'Esploratore del Campus', 'Hai raggiunto 30 punti.', 30),
('CAMPUS_HERO', 'Eroe del Campus', 'Hai raggiunto 60 punti.', 60);

INSERT INTO campus_events(title, description, category, city, event_date, capacity, active) VALUES
('Workshop Spring Boot', 'Laboratorio introduttivo su controller, service e repository.', 'Tecnologia', 'Ferrara', '2026-12-03 15:00:00', 25, TRUE),
('Torneo di scacchi', 'Torneo aperto agli studenti con classifica finale.', 'Sport', 'Ferrara', '2026-12-10 17:00:00', 16, TRUE),
('Career day', 'Incontro con aziende del territorio e presentazione di opportunità di tirocinio.', 'Carriera', 'Cento', '2026-12-18 09:30:00', 80, TRUE);

INSERT INTO enrollments(user_id, event_id, status) VALUES
(1, 1, 'ACTIVE'),
(2, 2, 'ACTIVE');

INSERT INTO user_badges(user_id, badge_id) VALUES
(1, 1),
(2, 1);
