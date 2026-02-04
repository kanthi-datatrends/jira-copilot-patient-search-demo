-- Database initialization script for Patient Search Service
-- SCRUM-5: Implement Patient Search Functionality

-- Create patients table
CREATE TABLE IF NOT EXISTS patients (
    patient_id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    last_visit_date DATE,
    email VARCHAR(150),
    phone VARCHAR(20),
    active BOOLEAN DEFAULT TRUE,
    created_at DATE NOT NULL,
    CONSTRAINT chk_dob CHECK (date_of_birth <= CURRENT_DATE)
);

-- Create index on last_name for performance
CREATE INDEX IF NOT EXISTS idx_last_name ON patients(last_name);
CREATE INDEX IF NOT EXISTS idx_active ON patients(active);
CREATE INDEX IF NOT EXISTS idx_last_name_active ON patients(last_name, active);

-- Insert sample data for testing
INSERT INTO patients (first_name, last_name, date_of_birth, last_visit_date, email, phone, active, created_at) VALUES
('John', 'Smith', '1980-05-15', '2025-12-01', 'john.smith@email.com', '555-0001', TRUE, '2020-01-01'),
('Jane', 'Smithson', '1990-03-20', '2026-01-15', 'jane.smithson@email.com', '555-0002', TRUE, '2020-02-15'),
('Robert', 'Johnson', '1975-11-30', '2025-11-20', 'robert.johnson@email.com', '555-0003', TRUE, '2020-03-10'),
('Emily', 'Williams', '1985-07-08', '2026-01-05', 'emily.williams@email.com', '555-0004', TRUE, '2020-04-22'),
('Michael', 'Brown', '1992-09-25', '2025-12-15', 'michael.brown@email.com', '555-0005', TRUE, '2020-05-18'),
('Sarah', 'Davis', '1988-02-14', '2026-01-22', 'sarah.davis@email.com', '555-0006', TRUE, '2020-06-30'),
('David', 'Miller', '1979-12-03', '2025-10-30', 'david.miller@email.com', '555-0007', TRUE, '2020-07-12'),
('Lisa', 'Wilson', '1995-04-17', '2026-01-10', 'lisa.wilson@email.com', '555-0008', TRUE, '2020-08-25'),
('James', 'Moore', '1982-06-22', '2025-11-28', 'james.moore@email.com', '555-0009', TRUE, '2020-09-14'),
('Jennifer', 'Taylor', '1991-08-11', '2026-01-18', 'jennifer.taylor@email.com', '555-0010', TRUE, '2020-10-05');

-- Create a view for active patients
CREATE OR REPLACE VIEW active_patients AS
SELECT 
    patient_id,
    first_name,
    last_name,
    first_name || ' ' || last_name AS full_name,
    date_of_birth,
    last_visit_date,
    email,
    phone,
    created_at
FROM patients
WHERE active = TRUE;

COMMENT ON TABLE patients IS 'Patient records for healthcare system - SCRUM-5';
COMMENT ON COLUMN patients.patient_id IS 'Primary key - unique patient identifier';
COMMENT ON COLUMN patients.last_name IS 'Patient last name - indexed for search performance';
