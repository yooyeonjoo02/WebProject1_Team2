package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts/{postId}/comments")
public class CommentsViewController {

    private final CommentsService commentsService;
    private final PostService postService;

    public CommentsViewController(CommentsService commentsService, PostService postService) {

        this.commentsService = commentsService;
        this.postService = postService; // PostService 초기화
    }

    @GetMapping("/view")
    public String getCommentsPage(@PathVariable("postId") int postId, Model model) {
        List<CommentsDTO> comments = commentsService.getAllCommentsByPostId(postId);
        model.addAttribute("comments", comments);
        model.addAttribute("postId", postId);
        return "comments/comments"; // 댓글 목록 페이지
    }
    // 새로운 메서드 추가: 게시글과 댓글 모두 가져오기
    @GetMapping("/view2")
    public String getPostAndCommentsPage(@PathVariable("postId") int postId, Model model) {
        PostDTO post = postService.getPostById(postId); // 게시글 정보 가져오기
        List<CommentsDTO> comments = commentsService.getAllCommentsByPostId(postId); // 댓글 목록 가져오기

        model.addAttribute("post", post); // 게시글 정보 모델에 추가
        model.addAttribute("comments", comments); // 댓글 목록 모델에 추가
        model.addAttribute("postId", postId);

        return "comments/postWithComments"; // 게시글과 댓글을 모두 보여주는 페이지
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
