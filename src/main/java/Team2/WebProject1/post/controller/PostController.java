package Team2.WebProject1.post.controller;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.post.dto.PostDTO;
import Team2.WebProject1.post.service.PostService;
import Team2.WebProject1.user.dto.UserDTO;
//import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // ---------------------------------------------------------------------------------
    // 게시판에 있는 특정 게시글 가져오기
    @GetMapping("/boards/{board_id}/posts/{post_id}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable("board_id") Board boardId, @PathVariable("post_id") int postId) {
        PostDTO post = (PostDTO) postService.getPostById(boardId, postId);
        if (post != null) {
            return ResponseEntity.ok(post);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    //------------------------------------------------------------------------------
    @PostMapping("/posts/boards/{board_id}/posts")
    public String createPost(@RequestParam String title,
                             @RequestParam String detail,
                             @PathVariable Board boardId,
                             RedirectAttributes redirectAttributes) {
        postService.savePost(title, detail, boardId);
        redirectAttributes.addFlashAttribute("message", "게시글이 성공적으로 등록되었습니다!");
        return "redirect:/some-page"; // 성공 후 이동할 페이지
    }
    //-----------------------------------------------------------------------------------------------
    @PostMapping("/posts/update/{post_id}")
    public String updatePost(@PathVariable("post_id") int postId, @RequestParam String title, @RequestParam String detail) {
        // Post 업데이트 로직
        return "redirect:/posts/" + postId;
    }

    @PostMapping("/posts/delete/{post_id}")
    public String deletePost(@PathVariable("post_id") int postId) {
        // Post 삭제 로직
        return "redirect:/posts";
    }

}
