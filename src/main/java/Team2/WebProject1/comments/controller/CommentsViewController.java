package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts/{postId}/comments")
public class CommentsViewController {

    private final CommentsService commentsService;

    public CommentsViewController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    @GetMapping("/view")
    public String getCommentsPage(@PathVariable("postId") int postId, Model model) {
        List<CommentsDTO> comments = commentsService.getAllCommentsByPostId(postId);
        model.addAttribute("comments", comments);
        model.addAttribute("postId", postId);
        return "comments/comments"; // 댓글 목록 페이지
    }

    @GetMapping("/new")
    public String getNewCommentPage(@PathVariable("postId") int postId, Model model) {
        model.addAttribute("comment", new CommentsDTO());
        model.addAttribute("postId", postId);
        return "comments/newComment"; // 새 댓글 작성 페이지
    }

    @GetMapping("/{id}/edit")
    public String getEditCommentPage(@PathVariable("id") int id, @PathVariable("postId") int postId, Model model) {
        CommentsDTO comment = commentsService.getCommentById(id);
        model.addAttribute("comment", comment);
        model.addAttribute("postId", postId);
        return "comments/editComment"; // 댓글 수정 페이지
    }
}
