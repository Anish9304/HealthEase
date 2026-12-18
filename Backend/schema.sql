-- ============================================================
-- volunteer_db  —  Run this once to set up the database
-- ============================================================

CREATE DATABASE IF NOT EXISTS caresync;
USE caresync;

-- Hibernate will auto-create the tables via spring.jpa.hibernate.ddl-auto=update
-- But you can also run this manually as a reference:

CREATE TABLE IF NOT EXISTS users (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100)  NOT NULL,
    email       VARCHAR(150)  NOT NULL UNIQUE,
    password    VARCHAR(255)  NOT NULL,
    phone       VARCHAR(20)   NOT NULL,
    address     VARCHAR(255),
    role        ENUM('VOLUNTEER', 'SENIOR_CITIZEN') NOT NULL
);

CREATE TABLE IF NOT EXISTS help_requests (
    id                       BIGINT AUTO_INCREMENT PRIMARY KEY,
    title                    VARCHAR(200)   NOT NULL,
    description              VARCHAR(1000)  NOT NULL,
    category                 VARCHAR(100),
    status                   ENUM('OPEN', 'ACCEPTED') NOT NULL DEFAULT 'OPEN',
    senior_citizen_id        BIGINT NOT NULL,
    accepted_by_volunteer_id BIGINT,
    created_at               DATETIME NOT NULL,
    accepted_at              DATETIME,

    FOREIGN KEY (senior_citizen_id)        REFERENCES users(id),
    FOREIGN KEY (accepted_by_volunteer_id) REFERENCES users(id)
);

-- ============================================================
-- Sample seed data for testing
-- ============================================================

INSERT INTO users (name, email, password, phone, address, role) VALUES
('Ramesh Kumar',  'ramesh@example.com',  'pass123', '9876543210', 'Raipur, CG',     'SENIOR_CITIZEN'),
('Sunita Devi',   'sunita@example.com',  'pass123', '9876543211', 'Bilaspur, CG',   'SENIOR_CITIZEN'),
('Arjun Sharma',  'arjun@example.com',   'pass123', '9876543212', 'Civil Lines, Raipur', 'VOLUNTEER'),
('Priya Patel',   'priya@example.com',   'pass123', '9876543213', 'Telibandha, Raipur',  'VOLUNTEER');
