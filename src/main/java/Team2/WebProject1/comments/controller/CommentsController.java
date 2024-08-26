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
    public String updateComment(@PathVariable("id") int id, @PathVariable("postId") int postId, @ModelAttribute CommentsDTO commentDetails) {
        // date 필드를 현재 시간으로 설정
        commentDetails.setDate(LocalDateTime.now());

        CommentsDTO updatedComment = commentsService.updateComment(id, commentDetails);
        if (updatedComment != null && updatedComment.getPostId() == postId) {
            // 댓글 수정 후 리디렉션할 경로 설정
            return String.format("redirect:/posts/%d/comments/view2", postId);
        } else {

            return "redirect:/error";
        }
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
