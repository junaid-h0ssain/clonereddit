-- Sample Users (passwords are BCrypt encoded for 'password123')
INSERT INTO users (name, email, password, profession, role) VALUES
('John Doe', 'john@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MqrqBuBjZq9oE.vN0mJj7L9Y1kxOKHG', 'Software Developer', 'USER'),
('Jane Smith', 'jane@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MqrqBuBjZq9oE.vN0mJj7L9Y1kxOKHG', 'Data Scientist', 'USER'),
('Admin User', 'admin@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MqrqBuBjZq9oE.vN0mJj7L9Y1kxOKHG', 'System Administrator', 'ADMIN');

-- Sample Posts
INSERT INTO posts (title, contents, user_id, created_at) VALUES
('Welcome to CloneReddit!', 'This is the first post on our platform. Feel free to share your thoughts and engage with the community!', 1, CURRENT_TIMESTAMP),
('Tips for New Developers', 'Here are some tips for new developers: 1) Practice every day, 2) Read documentation, 3) Build projects, 4) Ask questions, 5) Never give up!', 1, CURRENT_TIMESTAMP),
('Data Science in 2026', 'The field of data science continues to evolve. Machine learning models are becoming more accessible and powerful than ever.', 2, CURRENT_TIMESTAMP),
('Best Programming Languages to Learn', 'In my opinion, the top languages to learn are: Java, Python, JavaScript, and Rust. Each has its own strengths and use cases.', 2, CURRENT_TIMESTAMP),
('Community Guidelines', 'Please be respectful to all members. No spam, harassment, or inappropriate content will be tolerated.', 3, CURRENT_TIMESTAMP);
