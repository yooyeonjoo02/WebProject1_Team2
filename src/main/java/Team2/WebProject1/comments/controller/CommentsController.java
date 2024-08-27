package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.servlet.http.HttpSession;

@Controller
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
    public String createComment(@PathVariable("postId") int postId, @ModelAttribute CommentsDTO comment, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/users/login";
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        comment.setUsrId(loggedInUser.getUsrId());

        // 요청 경로에서 가져온 게시글 ID를 DTO에 설정
        comment.setPostId(postId);

        // 현재 시간을 댓글의 date 필드에 설정
        comment.setDate(LocalDateTime.now());

        commentsService.saveComment(comment);
        return String.format("redirect:/posts/%d/comments/view2", postId); // Redirect to the comments view page
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateComment(@PathVariable("id") int id, @PathVariable("postId") int postId, @ModelAttribute CommentsDTO commentDetails, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            // 사용자가 로그인하지 않은 경우 401 Unauthorized 응답
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        CommentsDTO existingComment = commentsService.getCommentById(id);
        if (existingComment == null || existingComment.getPostId() != postId) {
            // 댓글이 존재하지 않거나 게시글 ID가 일치하지 않는 경우 404 Not Found 응답
            return ResponseEntity.status(404).body("댓글을 찾을 수 없습니다.");
        }

        if (existingComment.getUsrId() != loggedInUser.getUsrId()) {
            // 로그인된 사용자가 이 댓글을 수정할 권한이 없음
            return ResponseEntity.status(403).body("수정 권한이 없습니다!");
        }

        // 댓글 내용을 수정하고 현재 시간을 설정
        existingComment.setContent(commentDetails.getContent());
        existingComment.setDate(LocalDateTime.now());
        CommentsDTO updatedComment = commentsService.updateComment(id, existingComment);

        return ResponseEntity.ok(updatedComment); // 수정된 댓글 데이터를 JSON으로 반환
    }

    @DeleteMapping("/{id}")
    public String deleteComment(@PathVariable("id") int id, @PathVariable("postId") int postId) {
        CommentsDTO comment = commentsService.getCommentById(id);
        if (comment != null && comment.getPostId() == postId) {
            if (commentsService.deleteComment(id)) {
                return String.format("redirect:/posts/%d/comments/view2", postId); // Redirect to the comments view page
            }
        }
        return String.valueOf(ResponseEntity.notFound().build());
    }
}
