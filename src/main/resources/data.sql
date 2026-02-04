-- Sample data for H2 in-memory database
-- SCRUM-5: Implement Patient Search Functionality

INSERT INTO patients (patient_id, first_name, last_name, date_of_birth, last_visit_date, email, phone, active, created_at) VALUES
(1, 'John', 'Smith', '1980-05-15', '2025-12-01', 'john.smith@email.com', '555-0001', TRUE, '2020-01-01'),
(2, 'Jane', 'Smithson', '1990-03-20', '2026-01-15', 'jane.smithson@email.com', '555-0002', TRUE, '2020-02-15'),
(3, 'Robert', 'Johnson', '1975-11-30', '2025-11-20', 'robert.johnson@email.com', '555-0003', TRUE, '2020-03-10'),
(4, 'Emily', 'Williams', '1985-07-08', '2026-01-05', 'emily.williams@email.com', '555-0004', TRUE, '2020-04-22'),
(5, 'Michael', 'Brown', '1992-09-25', '2025-12-15', 'michael.brown@email.com', '555-0005', TRUE, '2020-05-18'),
(6, 'Sarah', 'Davis', '1988-02-14', '2026-01-22', 'sarah.davis@email.com', '555-0006', TRUE, '2020-06-30'),
(7, 'David', 'Miller', '1979-12-03', '2025-10-30', 'david.miller@email.com', '555-0007', TRUE, '2020-07-12'),
(8, 'Lisa', 'Wilson', '1995-04-17', '2026-01-10', 'lisa.wilson@email.com', '555-0008', TRUE, '2020-08-25'),
(9, 'James', 'Moore', '1982-06-22', '2025-11-28', 'james.moore@email.com', '555-0009', TRUE, '2020-09-14'),
(10, 'Jennifer', 'Taylor', '1991-08-11', '2026-01-18', 'jennifer.taylor@email.com', '555-0010', TRUE, '2020-10-05');
