package Team2.WebProject1.posts.controller;

import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.service.PostService;
import jakarta.servlet.http.HttpSession;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/api/boards/{boardId}/posts")
public class PostsController {

    private final PostService postService;

    public PostsController(PostService postService) {
        this.postService = postService;
    }
    //----------------------------------------------------------------------------------------
    @PostMapping
    public Object createPost(@PathVariable("boardId") int boardId, @ModelAttribute PostDTO post, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            // Redirect to the login page if the user is not logged in
            return new RedirectView("/users/login");
        }

        post.setUsrId(loggedInUser.getUsrId());
        post.setBoardId(boardId);
        post.setPostDate(LocalDateTime.now());

        postService.savePost(post);

        // Redirect to the non-API path after successful creation
        return new RedirectView("/boards/" + boardId + "/posts");
    }

    //----------------------------------------------------------------------------------
//    @PutMapping("/{postId}")
//    public ResponseEntity<Void> updatePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, @RequestBody PostDTO postDetails) {
//        postDetails.setPostUpdated(LocalDateTime.now());
//
//        PostDTO updatedPost = postService.updatePost(postId, postDetails);
//        if (updatedPost != null && updatedPost.getBoardId() == boardId) {
//            return ResponseEntity.noContent().build(); // No Content
//        } else {
//            return ResponseEntity.notFound().build(); // Not Found
//        }
//    }
    @PutMapping("/{postId}")
    public RedirectView updatePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, @ModelAttribute PostDTO postDetails) {
        postDetails.setPostUpdated(LocalDateTime.now());

        PostDTO updatedPost = postService.updatePost(postId, postDetails);
        if (updatedPost != null && updatedPost.getBoardId() == boardId) {
            return new RedirectView("/boards/" + boardId + "/posts/" + postId); // 게시글 상세 페이지로 리디렉션
        } else {
            return new RedirectView("/error"); // 에러 처리
        }
    }
    //---------------------------------------------------------------------------------------------------------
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

    //    @GetMapping
//    public ResponseEntity<List<PostDTO>> getAllPosts(@PathVariable("boardId") int boardId) {
//        List<PostDTO> posts = postService.getAllPostsByBoardId(boardId);
//        return ResponseEntity.ok(posts);
//    }
//
//    @GetMapping("/{postId}")
//    public ResponseEntity<PostDTO> getPostById(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
//        PostDTO post = postService.getPostById(postId);
//        if (post != null && post.getBoardId() == boardId) {
//            return ResponseEntity.ok(post);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
}
