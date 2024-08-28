package Team2.WebProject1.posts.controller;
import Team2.WebProject1.board.dto.BoardResponseDTO;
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
    @PutMapping("/{postId}")
    public RedirectView updatePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, @ModelAttribute PostDTO postDetails, HttpSession session) {
        postDetails.setPostUpdated(LocalDateTime.now());

        PostDTO existingPost = postService.getPostById(postId);
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            // Redirect to the login page if the user is not logged in
            return new RedirectView("/users/login");
        } else if(existingPost.getUsrId() != loggedInUser.getUsrId()){
            return new RedirectView("/posts/" + postId + "/comments/view2");
        }

        PostDTO updatedPost = postService.updatePost(postId, postDetails);
        if (updatedPost != null && updatedPost.getBoardId() == boardId) {
//            return new RedirectView("/boards/" + boardId + "/posts/" + postId); // 게시글 상세 페이지로 리디렉션
            return new RedirectView("/posts/" + postId + "/comments/view2");
        } else {
            return new RedirectView("/error"); // 에러 처리
        }
    }
    //---------------------------------------------------------------------------------------------------------
    // 게시글 삭제하기
    @DeleteMapping("/{postId}")
    public String deletePost(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, HttpSession session) {

        PostDTO existingPost = postService.getPostById(postId);
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            // 절대 경로로 로그인 페이지로 리다이렉트
            return "redirect:/users/login";
        } else if(existingPost.getUsrId() != loggedInUser.getUsrId()){
            return "redirect:/boards/" + boardId + "/posts";
        }

        postService.deletePost(postId);
        // 삭제 후 목록 페이지로 리다이렉션
        return "redirect:/boards/" + boardId + "/posts";
    }
}
