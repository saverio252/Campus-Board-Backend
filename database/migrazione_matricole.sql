USE campusquestdb;

ALTER TABLE users ADD COLUMN matricola VARCHAR(20) UNIQUE;

UPDATE users SET matricola = '100001' WHERE email = 'anna.rossi@unife.it';
UPDATE users SET matricola = '100002' WHERE email = 'luca.bianchi@unife.it';
