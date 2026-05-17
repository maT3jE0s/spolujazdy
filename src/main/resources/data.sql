INSERT INTO users (email, name, phone, password, banned, role, photo) VALUES

('user1@example.com', 'Adam Novak', '0901000001', 'pass1', false, 'USER', NULL),
('user2@example.com', 'Branislav Kral', '0901000002', 'pass2', false, 'USER', NULL),
('user3@example.com', 'Cyril Urban', '0901000003', 'pass3', false, 'USER', NULL),
('user4@example.com', 'Daniela Mrazova', '0901000004', 'pass4', false, 'USER', NULL),
('user5@example.com', 'Eva Hricova', '0901000005', 'pass5', false, 'USER', NULL),
('user6@example.com', 'Filip Janik', '0901000006', 'pass6', false, 'USER', NULL),
('user7@example.com', 'Gabriela Siska', '0901000007', 'pass7', false, 'USER', NULL),
('user8@example.com', 'Hana Bielikova', '0901000008', 'pass8', false, 'USER', NULL),
('user9@example.com', 'Ivan Surovy', '0901000009', 'pass9', false, 'USER', NULL),
('user10@example.com', 'Jana Kollarova', '0901000010', 'pass10', false, 'USER', NULL),
('user11@example.com', 'Karol Varga', '0901000011', 'pass11', false, 'USER', NULL),
('user12@example.com', 'Laura Simkova', '0901000012', 'pass12', false, 'USER', NULL),
('user13@example.com', 'Marek Ondrejka', '0901000013', 'pass13', false, 'USER', NULL),
('user14@example.com', 'Natalia Hruska', '0901000014', 'pass14', false, 'USER', NULL),

('driver1@example.com', 'Matej Mecar', '0902000001', 'driver1', false, 'DRIVER', NULL),
('driver2@example.com', 'Lukas Benko', '0902000002', 'driver2', false, 'DRIVER', NULL),
('driver3@example.com', 'Tomas Hlavac', '0902000003', 'driver3', false, 'DRIVER', NULL),
('driver4@example.com', 'Peter Holub', '0902000004', 'driver4', false, 'DRIVER', NULL),
('driver5@example.com', 'Richard Kmet', '0902000005', 'driver5', false, 'DRIVER', NULL),
('driver6@example.com', 'Samuel Tuma', '0902000006', 'driver6', false, 'DRIVER', NULL);


INSERT INTO rides (from_city, to_city, departure_time, price, seats, driver_id) VALUES
('Brno', 'Praha', '2026-05-20 08:00', 15, 3, 15),
('Brno', 'Praha', '2026-05-20 15:30', 18, 2, 16),
('Brno', 'Praha', '2026-05-21 09:45', 14, 3, 17),

('Bratislava', 'Brno', '2026-05-22 10:00', 12, 4, 18),
('Bratislava', 'Brno', '2026-05-23 14:20', 13, 3, 19),
('Bratislava', 'Brno', '2026-05-24 07:30', 11, 2, 20),

('Košice', 'Prešov', '2026-05-20 06:50', 5, 4, 15),
('Košice', 'Prešov', '2026-05-21 17:10', 6, 3, 16),
('Košice', 'Prešov', '2026-05-22 12:00', 5, 4, 17),

('Žilina', 'Bratislava', '2026-05-25 08:15', 20, 3, 18),
('Žilina', 'Bratislava', '2026-05-26 16:40', 22, 2, 19),
('Žilina', 'Bratislava', '2026-05-27 09:00', 19, 3, 20),

('Nitra', 'Trnava', '2026-05-20 11:00', 7, 4, 15),
('Nitra', 'Trnava', '2026-05-21 13:30', 8, 3, 16),
('Nitra', 'Trnava', '2026-05-22 18:20', 7, 2, 17),

('Praha', 'Brno', '2026-05-23 07:45', 16, 3, 18),
('Praha', 'Brno', '2026-05-24 19:00', 17, 2, 19),
('Praha', 'Brno', '2026-05-25 10:30', 15, 3, 20),

('Ostrava', 'Brno', '2026-05-20 09:10', 10, 4, 15),
('Ostrava', 'Brno', '2026-05-21 14:50', 11, 3, 16),
('Ostrava', 'Brno', '2026-05-22 08:20', 10, 4, 17),

('Banská Bystrica', 'Zvolen', '2026-05-23 12:00', 4, 4, 18),
('Banská Bystrica', 'Zvolen', '2026-05-24 15:10', 4, 3, 19),
('Banská Bystrica', 'Zvolen', '2026-05-25 07:40', 3, 4, 20),

('Trenčín', 'Žilina', '2026-05-26 09:30', 9, 3, 15),
('Trenčín', 'Žilina', '2026-05-27 17:00', 10, 2, 16),
('Trenčín', 'Žilina', '2026-05-28 11:20', 9, 3, 17),

('Brno', 'Ostrava', '2026-05-29 08:00', 12, 3, 18),
('Brno', 'Ostrava', '2026-05-29 18:30', 13, 2, 19),
('Brno', 'Ostrava', '2026-05-30 07:15', 11, 4, 20);


INSERT INTO reservations (ride_id, passenger_id, status) VALUES
(1, 1, 'APPROVED'),
(1, 2, 'APPROVED'),
(1, 3, 'REJECTED'),
(1, 4, 'APPROVED'),

(2, 5, 'APPROVED'),
(2, 6, 'PENDING'),
(2, 7, 'REJECTED'),

(3, 8, 'APPROVED'),
(3, 9, 'APPROVED'),
(3, 10, 'REJECTED'),

(4, 11, 'APPROVED'),
(4, 12, 'APPROVED'),
(4, 13, 'REJECTED'),
(4, 14, 'PENDING'),

(5, 1, 'APPROVED'),
(5, 2, 'APPROVED'),
(5, 3, 'REJECTED'),

(6, 4, 'APPROVED'),
(6, 5, 'PENDING'),

(7, 6, 'APPROVED'),
(7, 7, 'APPROVED'),
(7, 8, 'REJECTED'),
(7, 9, 'APPROVED'),

(8, 10, 'APPROVED'),
(8, 11, 'PENDING'),
(8, 12, 'REJECTED'),

(9, 13, 'APPROVED'),
(9, 14, 'APPROVED'),
(9, 1, 'REJECTED'),
(9, 2, 'APPROVED'),

(10, 3, 'APPROVED'),
(10, 4, 'APPROVED'),
(10, 5, 'REJECTED'),

(11, 6, 'APPROVED'),
(11, 7, 'PENDING'),

(12, 8, 'APPROVED'),
(12, 9, 'APPROVED'),
(12, 10, 'REJECTED'),

(13, 11, 'APPROVED'),
(13, 12, 'APPROVED'),
(13, 13, 'REJECTED'),

(14, 14, 'APPROVED'),
(14, 1, 'PENDING'),

(15, 2, 'APPROVED'),
(15, 3, 'APPROVED'),
(15, 4, 'REJECTED'),

(16, 5, 'APPROVED'),
(16, 6, 'APPROVED'),
(16, 7, 'REJECTED'),

(17, 8, 'APPROVED'),
(17, 9, 'PENDING'),

(18, 10, 'APPROVED'),
(18, 11, 'APPROVED'),
(18, 12, 'REJECTED'),

(19, 13, 'APPROVED'),
(19, 14, 'APPROVED'),
(19, 1, 'REJECTED'),
(19, 2, 'APPROVED'),

(20, 3, 'APPROVED'),
(20, 4, 'PENDING'),
(20, 5, 'REJECTED'),

(21, 6, 'APPROVED'),
(21, 7, 'APPROVED'),
(21, 8, 'REJECTED'),
(21, 9, 'APPROVED'),

(22, 10, 'APPROVED'),
(22, 11, 'PENDING'),
(22, 12, 'REJECTED'),
(22, 13, 'APPROVED'),

(23, 14, 'APPROVED'),
(23, 1, 'APPROVED'),
(23, 2, 'REJECTED'),

(24, 3, 'APPROVED'),
(24, 4, 'APPROVED'),
(24, 5, 'REJECTED'),
(24, 6, 'PENDING'),

(25, 7, 'APPROVED'),
(25, 8, 'APPROVED'),
(25, 9, 'REJECTED'),

(26, 10, 'APPROVED'),
(26, 11, 'PENDING'),

(27, 12, 'APPROVED'),
(27, 13, 'APPROVED'),
(27, 14, 'REJECTED'),

(28, 1, 'APPROVED'),
(28, 2, 'APPROVED'),
(28, 3, 'REJECTED'),

(29, 4, 'APPROVED'),
(29, 5, 'PENDING'),

(30, 6, 'APPROVED'),
(30, 7, 'APPROVED'),
(30, 8, 'REJECTED');

INSERT INTO vehicles (ecv, model, vehicle_year, seat, color, owner_id) VALUES

('BA123AA', 'Skoda Octavia', 2020, 5, 'Black', 15),
('BA456BB', 'Volkswagen Passat', 2019, 5, 'White', 15),

('KE111AA', 'BMW 3', 2021, 5, 'Blue', 16),
('KE222BB', 'Audi A4', 2018, 5, 'Gray', 16),

('TT333CC', 'Mercedes C', 2022, 5, 'Black', 17),
('TT444DD', 'Toyota Corolla', 2020, 5, 'Red', 17),

('NR555EE', 'Skoda Superb', 2021, 5, 'Silver', 18),
('NR666FF', 'Peugeot 508', 2019, 5, 'White', 18),

('ZA777GG', 'Hyundai i30', 2018, 5, 'Blue', 19),
('ZA888HH', 'Kia Ceed', 2020, 5, 'Black', 19),

('PO999II', 'Ford Focus', 2017, 5, 'Gray', 20),
('PO000JJ', 'Renault Megane', 2021, 5, 'White', 20);


UPDATE rides SET vehicle_ecv = 'Skoda Octavia (BA123AA)' WHERE id IN (1, 7, 13, 19, 25);
UPDATE rides SET vehicle_ecv = 'Volkswagen Passat (BA456BB)' WHERE id IN (2, 26);

UPDATE rides SET vehicle_ecv = 'BMW 3 (KE111AA)' WHERE id IN (3, 8, 14, 20);
UPDATE rides SET vehicle_ecv = 'Audi A4 (KE222BB)' WHERE id IN (27);

UPDATE rides SET vehicle_ecv = 'Mercedes C (TT333CC)' WHERE id IN (4, 9, 15, 21);
UPDATE rides SET vehicle_ecv = 'Toyota Corolla (TT444DD)' WHERE id IN (28);

UPDATE rides SET vehicle_ecv = 'Skoda Superb (NR555EE)' WHERE id IN (5, 10, 16, 22);
UPDATE rides SET vehicle_ecv = 'Peugeot 508 (NR666FF)' WHERE id IN (29);

UPDATE rides SET vehicle_ecv = 'Hyundai i30 (ZA777GG)' WHERE id IN (6, 11, 17, 23);
UPDATE rides SET vehicle_ecv = 'Kia Ceed (ZA888HH)' WHERE id IN (30);

UPDATE rides SET vehicle_ecv = 'Ford Focus (PO999II)' WHERE id IN (12, 18, 24);