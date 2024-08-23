package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/posts/{postId}/comments")
public class CommentsController {

    private final CommentsService commentsService;

    public CommentsController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    @GetMapping
    public List<CommentsDTO> getAllComments(@PathVariable("postId") int postId) {
        // 특정 게시글에 대한 모든 댓글을 가져오는 메서드
        return commentsService.getAllCommentsByPostId(postId);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CommentsDTO> getCommentById(@PathVariable("id") int id, @PathVariable("postId") int postId) {
        CommentsDTO comment = commentsService.getCommentById(id);
        if (comment != null && comment.getPostId() == postId) {
            return ResponseEntity.ok(comment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<String> createComment(@PathVariable("postId") int postId, @RequestBody CommentsDTO comment, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return ResponseEntity.status(401).body("Unauthorized: Please log in first.");
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        comment.setUsrId(loggedInUser.getUsrId());

        // 요청 경로에서 가져온 게시글 ID를 DTO에 설정
        comment.setPostId(postId);

        commentsService.saveComment(comment);
        return ResponseEntity.ok("댓글이 성공적으로 생성되었습니다.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentsDTO> updateComment(@PathVariable("id") int id, @PathVariable("postId") int postId, @RequestBody CommentsDTO commentDetails) {
        CommentsDTO updatedComment = commentsService.updateComment(id, commentDetails);
        if (updatedComment != null && updatedComment.getPostId() == postId) {
            return ResponseEntity.ok(updatedComment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable("id") int id, @PathVariable("postId") int postId) {
        CommentsDTO comment = commentsService.getCommentById(id);
        if (comment != null && comment.getPostId() == postId) {
            if (commentsService.deleteComment(id)) {
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }
}
