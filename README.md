# 운동 커뮤니티 만들기
**Spring Boot + Thymeleaf**를 사용한 웹 애플리케이션

## 🖥️ 프로젝트 소개
여러 운동 관련 게시판을 만들고, 각 게시판 안에서 게시글과 댓글로 서로 소통할 수 있도록 만든 웹 애플리케이션입니다.

### 개발 기간
- 2024.08.19 ~ 2024.08.30

### 🧑‍🤝‍🧑 개발 인원
이하 인원이 CRUD로 구현하였습니다:

- **Users**: 최병욱
- **Board**: 박유찬
- **Post**: 유연주
- **Comments**: 백승주

### ⚙️ 개발 환경
- **Java**: Java 22
- **Framework**: Spring Boot 3.3.2
- **Database**: H2
- **ORM**: JPA, Jdbc

### 🔗 ERD
<img src="./img/erd-diagram.png" width="450" height="450">

###  의존 라이브러리
알겠습니다. 설명 없이 의존 라이브러리만 정리해서 제공하겠습니다:

---

### 프로젝트 의존 라이브러리

1. `org.springframework.boot:spring-boot-starter-thymeleaf`
2. `org.springframework.boot:spring-boot-starter-data-jpa`
3. `org.springframework.boot:spring-boot-starter-jdbc`
4. `org.springframework.boot:spring-boot-starter-web`
5. `org.projectlombok:lombok`
6. `org.springframework.boot:spring-boot-devtools`
7. `com.h2database:h2`
8. `org.springframework.boot:spring-boot-configuration-processor`
9. `org.junit.platform:junit-platform-launcher`
10. `org.springframework.boot:spring-boot-starter-test`

## 📌 주요 기능

### 사용자 페이지
- 로그인 기능
- 로그아웃 기능
- 회원정보 수정
- 회원가입

### 게시판 페이지
- 게시판 생성
- 게시판 조회
- 게시판 수정
- 게시판 삭제

### 게시글 페이지
- 게시글 작성
- 게시글 조회
- 게시글 수정
- 게시글 삭제

### 댓글
- 댓글 작성 : 댓글 페이지 옆에 등록 버튼을 눌러 댓글을 작성 가능하다.

<img src="./img/erd-diagram.png" width="450" height="450">

- 댓글 조회 :  게시글 조회와 함께 댓글 조회도 가능하다. 해당 페이지에는 댓글의 내용과 댓글을 작성한 user의 이름이 나타난다. 

<img src="./img/webpage1.PNG" width="450" height="200">

- 댓글 수정 : 해당 댓글이 본인이 작성한 댓글일 경우(UserID가 동일) 댓글 수정이 가능하다. 수정 버튼을 누르면 숨겨진 수정 폼이 나타나 댓글 수정이 가능하다.
<img src="./img/erd-diagram.png" width="450" height="450">
- 댓글 삭제 : 해당 댓글이 본인이 작성한 댓글일 경우(UserID가 동일) 댓글 삭제가 가능하다. 비동기 방식으로 fetch 함수를 사용해 새로고침하지않아도 삭제된 것을 바로 확인가능하다.
<img src="./img/erd-diagram.png" width="450" height="450">
