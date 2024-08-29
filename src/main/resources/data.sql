INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user1@example.com', 'password123', '손흥민', '010-1234-5678', '축구');

INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user2@example.com', 'password456', '김민재', '010-2345-6789', '농구');

INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports)
VALUES ('user3@example.com', 'password789', '황희찬', '010-3456-7890', '테니스');

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('축구 게시판', '축구 관련 모임 및 글을 올리는 게시판입니다', '2024-08-23 10:00:00', 1);

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('농구 게시판', '농구 관련 모임 및 글을 올리는 게시판입니다', '2024-08-23 11:00:00', 2);

INSERT INTO Board (brd_name, brd_intro, brd_date, usr_id)
VALUES ('테니스 게시판', '테니스 관련 모임 및 글을 올리는 게시판입니다', '2024-08-23 12:00:00', 3);

-- 'Football Training Tips' 포스트는 'Football Forum' 보드(1)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('축구 모임 0830, 장소: 앨리스 성수랩', '축구 모임 모집합니다. 장소는 성수 앨리스랩, 일시는 0830입니다. 참가 희망하시는 분들 댓글 달아주세요', '2024-08-23 09:00:00', '2024-08-23 09:30:00', 1, 1);

-- 'Basketball Tactics' 포스트는 'Basketball Insights' 보드(2)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('농구 꿀팁 방출#1', '1 : 공을 튀긴다', '2024-08-24 10:00:00', '2024-08-24 10:15:00', 2, 2);

-- 'Tennis Techniques' 포스트는 'Tennis Talk' 보드(3)에 속함
INSERT INTO Posts (post_name, post_content, post_date, post_updated, usr_id, board_id)
VALUES ('헤드 래디컬 테니스 라켓 팝니다', '헤드 래디컬 라켓 팝니다. 무게 300g, 3그립, 13만원에 팔아요', '2024-08-25 11:00:00', '2024-08-25 11:20:00', 3, 3);

INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('참가 희망합니다.', '2024-08-23 10:00:00', true, 2, 1);

INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('와! 꿀팁 감사합니다', '2024-08-24 11:00:00', true, 3, 2);

INSERT INTO Comments (content, date, registration, usr_id, post_id)
VALUES ('10만원 네고 되나요?', '2024-08-25 12:00:00', true, 1, 3);
