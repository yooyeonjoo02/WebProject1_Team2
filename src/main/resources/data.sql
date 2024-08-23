INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user1@example.com', 'password123', '손흥민', '010-1234-5678', '축구');

INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user2@example.com', 'password456', '김민재', '010-2345-6789', '농구');

INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user3@example.com', 'password789', '황희찬', '010-3456-7890', '테니스');

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('Football Forum', 'Discussion about football', '2024-08-23 10:00:00', 1);

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('Basketball Insights', 'All about basketball strategies', '2024-08-23 11:00:00', 2);

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('Tennis Talk', 'Talk about the latest tennis matches', '2024-08-23 12:00:00', 3);

-- 'Football Training Tips' 포스트는 'Football Forum' 보드(1)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('Football Training Tips', 'Learn the best football training techniques from experts.', '2024-08-23 09:00:00', '2024-08-23 09:30:00', 1, 1);

-- 'Basketball Tactics' 포스트는 'Basketball Insights' 보드(2)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('Basketball Tactics', 'Advanced tactics for winning basketball games.', '2024-08-24 10:00:00', '2024-08-24 10:15:00', 2, 2);

-- 'Tennis Techniques' 포스트는 'Tennis Talk' 보드(3)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('Tennis Techniques', 'Mastering tennis techniques for beginners.', '2024-08-25 11:00:00', '2024-08-25 11:20:00', 3, 3);


INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('Great tips! I will try them out.', '2024-08-23 10:00:00', true, 2, 1);


INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('Very informative post on tactics.', '2024-08-24 11:00:00', true, 3, 2);


INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('Thanks for the techniques! Very helpful.', '2024-08-25 12:00:00', true, 1, 3);

