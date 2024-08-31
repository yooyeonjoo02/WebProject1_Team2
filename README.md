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

<img src="./img/login_page.png" width="200" height="100">
<img src="./img/profile_page.png" width="200" height="100">
<img src="./img/edit_page.png" width="200" height="100">
<img src="./img/register_page.png" width="200" height="100">

- 로그인 기능 : 세션을 이용한 로그인을 구현하여 로그인 페이지에서 등록된 이메일과 비밀변호를 입력하고 로그인를 할 수 있다.
- 로그아웃 기능 : 마이페이지에 있는 로그아웃 버튼을 통해 로그인 상태를 해제할 수 있다.
- 회원정보 수정 : 회원정보 수정 페이지에서 유저 ID와 이메일을 제외한 나머지 정보를 수정할 수 있다.
- 회원가입 : 웹 페이지를 이용하기 위해 회원 가입 페이지에서 필요한 정보를 입력한 후 회원가입을 할 수 있다.

### 게시판 페이지
- 게시판 생성: 게시판을 생성할 수 있는 기능으로, 게시판 생성 버튼을 누르면 제목과 설명을 입력하여 새로운 게시판을 만든다.
- 게시판 조회: 모든 게시판 목록을 조회하거나 특정 게시판으로 들어가 댓글을 볼 수 있다.
- 게시판 수정: 사용자(user)가 자신이 생성한 게시판을 수정할 수 있는 기능, 제목이나 설명을 변경 가능.
- 게시판 삭제: 사용자(user)가 자신이 생성한 게시판을 삭제할 수 있는 기능.

### 게시글 페이지
<img src="img/post1.png" width="300" height="150">
<img src="img/updatePost.png" width="300" height="150">
<img src="img/newPost.png" width="300" height="150">

- 게시글 생성 : 로그인한 사용자는 게시글을 새로 생성할 수 있다. 
- 게시글 조회 : 사용자는 게시판에 존재하는 모든 게시글을 조회할 수 있다. 
- 게시글 수정 : 사용자가 자신이 생성한 게시글의 제목과 내용을 수정할 수 있다. (단, 다른 사용자가 생성한 게시글은 수정할 수 없다.)
- 게시글 삭제 : 사용자가 자신이 생성한 게시글을 삭제할 수 있다. (단, 다른 사용자가 생성한 게시글은 삭제할 수 없다.)

### 댓글 페이지


<img src="./img/webpage_comment.PNG" width="800" height="400">

- 댓글 작성 : 댓글 페이지 옆에 등록 버튼을 눌러 댓글을 작성 가능하다.
- 댓글 조회 :  게시글 조회와 함께 댓글 조회도 가능하다. 해당 페이지에는 댓글의 내용과 댓글을 작성한 user의 이름이 나타난다. 
- 댓글 수정 : 해당 댓글이 본인이 작성한 댓글일 경우(UserID가 동일) 댓글 수정이 가능하다. 수정 버튼을 누르면 숨겨진 수정 폼이 나타나 댓글 수정이 가능하다.
- 댓글 삭제 : 해당 댓글이 본인이 작성한 댓글일 경우(UserID가 동일) 댓글 삭제가 가능하다. 비동기 방식으로 fetch 함수를 사용해 새로고침하지않아도 삭제된 것을 바로 확인가능하다.

