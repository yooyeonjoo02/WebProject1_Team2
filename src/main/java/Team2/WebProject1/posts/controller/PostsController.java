package Team2.WebProject1.posts.controller;
import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.service.PostService;
import jakarta.servlet.http.HttpSession;
import Team2.WebProject1.user.dto.UserDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.time.LocalDateTime;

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
//    @DeleteMapping("/{postId}")
//    public ResponseEntity<PostDTO> deletePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
//        PostDTO post = postService.getPostById(postId);
//        if (post != null && post.getBoardId() == boardId) {
//            PostDTO deletedPost = postService.deletePost(postId);
//            if (deletedPost != null) {
//                return ResponseEntity.ok(deletedPost); // 성공적으로 삭제된 PostDTO 반환
//            }
//        }
//        return ResponseEntity.notFound().build(); // 찾을 수 없음
//    }

//    @PostMapping("/{postId}")
//    public RedirectView deletePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
//        PostDTO post = postService.getPostById(postId);
//        if (post != null && post.getBoardId() == boardId) {
//            postService.deletePost(postId);
//        }
//        //return "redirect:/boards/" + boardId + "/posts";
//        return new RedirectView("/boards/" + boardId + "/posts");
//    }

//    // 삭제 요청을 처리하는 컨트롤러 메소드
//    @DeleteMapping("/{postId}")
//    public String deletePost(@PathVariable("boardId") int boardId, @PathVariable("postId") int postId) {
//        PostDTO post = postService.getPostById(postId);
//        if (post != null && post.getBoardId() == boardId) {
//            postService.deletePost(postId);
//        }
//        return "redirect:/boards/" + boardId + "/posts";
//    }

    // 게시글 삭제하기
    @DeleteMapping("/{postId}")
    public String deletePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId) {
        postService.deletePost(postId);
        // 삭제 후 목록 페이지로 리다이렉션
        return "redirect:/boards/" + boardId + "/posts";
    }


}
