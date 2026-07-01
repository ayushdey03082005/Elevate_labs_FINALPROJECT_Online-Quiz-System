-- ============================================================
-- Online Quiz System - Database Schema (MySQL)
-- ============================================================

CREATE DATABASE IF NOT EXISTS quiz_system;
USE quiz_system;

-- Users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Quizzes table
CREATE TABLE quizzes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    duration_minutes INT NOT NULL DEFAULT 10,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Questions table
CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    quiz_id INT NOT NULL,
    question_text TEXT NOT NULL,
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL,
    option_c VARCHAR(255) NOT NULL,
    option_d VARCHAR(255) NOT NULL,
    correct_option CHAR(1) NOT NULL,   -- 'A', 'B', 'C', or 'D'
    marks INT DEFAULT 1,
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE
);

-- Results table (one row per quiz attempt)
CREATE TABLE quiz_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    quiz_id INT NOT NULL,
    score INT NOT NULL,
    total_questions INT NOT NULL,
    correct_answers INT NOT NULL,
    time_taken_seconds INT NOT NULL,
    attempted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE
);

-- Per-question answer detail (for the "results with correct answers" report)
CREATE TABLE quiz_answers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    result_id INT NOT NULL,
    question_id INT NOT NULL,
    selected_option CHAR(1),
    is_correct BOOLEAN,
    FOREIGN KEY (result_id) REFERENCES quiz_results(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

-- ============================================================
-- Sample data so the app works immediately
-- ============================================================
INSERT INTO quizzes (title, description, duration_minutes) VALUES
('Java Basics', 'Test your core Java knowledge', 5),
('General Knowledge', 'Mixed GK questions', 3);

INSERT INTO questions (quiz_id, question_text, option_a, option_b, option_c, option_d, correct_option, marks) VALUES
(1, 'Which keyword is used to inherit a class in Java?', 'extends', 'implements', 'inherits', 'super', 'A', 1),
(1, 'Which of these is not a Java primitive type?', 'int', 'boolean', 'String', 'char', 'C', 1),
(1, 'What is the default value of a boolean variable?', 'true', 'false', '0', 'null', 'B', 1),
(1, 'Which method is the entry point of a Java application?', 'start()', 'run()', 'main()', 'init()', 'C', 1),
(1, 'Which collection class allows duplicates and keeps insertion order?', 'HashSet', 'TreeSet', 'ArrayList', 'HashMap', 'C', 1),
(2, 'What is the capital of France?', 'Berlin', 'Madrid', 'Paris', 'Rome', 'C', 1),
(2, 'Which planet is known as the Red Planet?', 'Earth', 'Mars', 'Jupiter', 'Venus', 'B', 1),
(2, 'Who wrote the play Romeo and Juliet?', 'Charles Dickens', 'William Shakespeare', 'Mark Twain', 'Leo Tolstoy', 'B', 1),
(2, 'What is the largest ocean on Earth?', 'Atlantic', 'Indian', 'Arctic', 'Pacific', 'D', 1),
(2, 'How many continents are there on Earth?', '5', '6', '7', '8', 'C', 1);
