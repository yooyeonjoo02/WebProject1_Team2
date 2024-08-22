package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/comments")
public class CommentsController {

    private final CommentsService commentsService;

    public CommentsController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    @GetMapping
    public List<CommentsDTO> getAllComments() {
        return commentsService.getAllComments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentsDTO> getCommentById(@PathVariable("id") int id) {
        CommentsDTO comment = commentsService.getCommentById(id);
        if (comment != null) {
            return ResponseEntity.ok(comment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<String> createComment(@RequestBody CommentsDTO comment, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return ResponseEntity.status(401).body("Unauthorized: Please log in first.");
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        comment.setUsrId(loggedInUser.getUsrId());

        commentsService.saveComment(comment);
        return ResponseEntity.ok("댓글이 성공적으로 생성되었습니다.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentsDTO> updateComment(@PathVariable int id, @RequestBody CommentsDTO commentDetails) {
        CommentsDTO updatedComment = commentsService.updateComment(id, commentDetails);
        if (updatedComment != null) {
            return ResponseEntity.ok(updatedComment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable int id) {
        if (commentsService.deleteComment(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
