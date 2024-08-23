package Team2.WebProject1;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.user.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional // 트랜잭션 관리를 위해 추가
public class RelationshipTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void testEntityRelationships() {
        // 1. 사용자 생성
        User user = User.builder()
                .usrEmail("test@test.com")
                .usrPassword("password")
                .usrName("username")
                .usrPhone("010-1234-5678")
                .usrSports("soccer")
                .build();
        entityManager.persist(user); // 저장

        // 2. 게시판 생성
        Board board = new Board();
        board.setBrdName("Test Board");
        board.setBrdIntro("Intro to Test Board");
        board.setBrdDate(LocalDateTime.now());
        board.setUser(user);
        entityManager.persist(board); // 저장

        // 3. 게시물 생성
        Post post = new Post();
        post.setPostName("Test Post");
        post.setPostContent("This is a test post.");
        post.setPostDate(LocalDateTime.now());
        post.setUser(user);
        post.setBoard(board);
        entityManager.persist(post); // 저장

        // 4. 댓글 생성
        Comments comment = new Comments();
        comment.setContent("This is a comment.");
        comment.setDate(LocalDateTime.now());
        comment.setRegistration(true);
        comment.setUser(user);
        comment.setPost(post);
        entityManager.persist(comment); // 저장

        // 엔티티가 제대로 저장되었는지 모든 속성을 확인
        User savedUser = entityManager.find(User.class, user.getUsrId());
        assertNotNull(savedUser);
        assertEquals("test@test.com", savedUser.getUsrEmail());
        assertEquals("password", savedUser.getUsrPassword());
        assertEquals("username", savedUser.getUsrName());
        assertEquals("010-1234-5678", savedUser.getUsrPhone());
        assertEquals("soccer", savedUser.getUsrSports());

        Board savedBoard = entityManager.find(Board.class, board.getBoardId());
        assertNotNull(savedBoard);
        assertEquals("Test Board", savedBoard.getBrdName());
        assertEquals("Intro to Test Board", savedBoard.getBrdIntro());
        assertEquals(board.getBrdDate(), savedBoard.getBrdDate());
        assertEquals(savedUser.getUsrId(), savedBoard.getUser().getUsrId());

        Post savedPost = entityManager.find(Post.class, post.getPostId());
        assertNotNull(savedPost);
        assertEquals("Test Post", savedPost.getPostName());
        assertEquals("This is a test post.", savedPost.getPostContent());
        assertEquals(post.getPostDate(), savedPost.getPostDate());
        assertEquals(savedUser.getUsrId(), savedPost.getUser().getUsrId());
        assertEquals(savedBoard.getBoardId(), savedPost.getBoard().getBoardId());

        Comments savedComment = entityManager.find(Comments.class, comment.getCommentId());
        assertNotNull(savedComment);
        assertEquals("This is a comment.", savedComment.getContent());
        assertEquals(comment.getDate(), savedComment.getDate());
        assertEquals(true, savedComment.isRegistration());
        assertEquals(savedUser.getUsrId(), savedComment.getUser().getUsrId());
        assertEquals(savedPost.getPostId(), savedComment.getPost().getPostId());
    }
}
