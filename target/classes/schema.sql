CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    class_name VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS subjects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    subject_code VARCHAR(10) UNIQUE NOT NULL,
    subject_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS marks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    subject_id INT,
    marks_obtained INT,
    total_marks INT DEFAULT 100,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE
);

-- Insert some default subjects if they don't exist
INSERT IGNORE INTO subjects (subject_code, subject_name) VALUES ('CS101', 'Computer Science');
INSERT IGNORE INTO subjects (subject_code, subject_name) VALUES ('MA101', 'Mathematics');
INSERT IGNORE INTO subjects (subject_code, subject_name) VALUES ('PH101', 'Physics');
INSERT IGNORE INTO subjects (subject_code, subject_name) VALUES ('CH101', 'Chemistry');
INSERT IGNORE INTO subjects (subject_code, subject_name) VALUES ('EN101', 'English');
