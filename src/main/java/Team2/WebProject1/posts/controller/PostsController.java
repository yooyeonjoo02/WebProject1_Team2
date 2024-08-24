package Team2.WebProject1.posts.controller;

import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.service.PostService;
import jakarta.servlet.http.HttpSession;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController // JSON 형식의 응답을 반환할 때는 @RestController를 사용합니다.
@RequestMapping("/api/boards/{boardId}/posts")
public class PostsController {

    private final PostService postService;

    public PostsController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<List<PostDTO>> getAllPosts(@PathVariable("boardId") int boardId) {
        List<PostDTO> posts = postService.getAllPostsByBoardId(boardId);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
        PostDTO post = postService.getPostById(postId);
        if (post != null && post.getBoardId() == boardId) {
            return ResponseEntity.ok(post);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> createPost(@PathVariable("boardId") int boardId, @RequestBody PostDTO post, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return ResponseEntity.status(401).build(); // Unauthorized
        }

        post.setUsrId(loggedInUser.getUsrId());
        post.setBoardId(boardId);
        post.setPostDate(LocalDateTime.now());

        postService.savePost(post);
        return ResponseEntity.status(201).build(); // Created
    }

    @PutMapping("/{postId}")
    public ResponseEntity<Void> updatePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, @RequestBody PostDTO postDetails) {
        postDetails.setPostUpdated(LocalDateTime.now());

        PostDTO updatedPost = postService.updatePost(postId, postDetails);
        if (updatedPost != null && updatedPost.getBoardId() == boardId) {
            return ResponseEntity.noContent().build(); // No Content
        } else {
            return ResponseEntity.notFound().build(); // Not Found
        }
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
        PostDTO post = postService.getPostById(postId);
        if (post != null && post.getBoardId() == boardId) {
            if (postService.deletePost(postId)) {
                return ResponseEntity.noContent().build(); // No Content
            }
        }
        return ResponseEntity.notFound().build(); // Not Found
    }
}
