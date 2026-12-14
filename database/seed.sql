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
