package Team2.WebProject1.posts.controller;

import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/boards/{boardId}/posts") // 명확하게 뷰를 제공하는 경로로 분리
public class PostViewController {

    private final PostService postService;

    public PostViewController(PostService postService) {
        this.postService = postService;
    }
    //--------------------------------------------------------------------------------
//    @GetMapping
//    public String getPostsPage(@PathVariable("boardId") int boardId, @PathVariable("brdName") String brdName, Model model) {
//        List<PostDTO> posts = postService.getAllPostsByBoardId(boardId);
//        // 여기서 brdName은 다른 방법으로 가져와야 할 수 있습니다.
//        String postss = postService.getBoardNameById(brdName);
//        model.addAttribute("posts", posts);
//        model.addAttribute("boardId", boardId);
//        model.addAttribute("brdName", brdName);
//        return "posts/posts"; // 게시글 목록 페이지
//    }
    @GetMapping
    public String getPostsPage(@PathVariable("boardId") int boardId, Model model) {
        List<PostDTO> posts = postService.getAllPostsByBoardId(boardId);
        String boardName = postService.getBoardNameById(boardId); // 보드 ID로 보드 이름 가져오기
        model.addAttribute("posts", posts);
        model.addAttribute("boardId", boardId);
        model.addAttribute("brdName", boardName); // 모델에 보드 이름 추가
        return "posts/posts"; // 게시글 목록 페이지
    }

    @GetMapping("/new")
    public String getNewPostPage(@PathVariable("boardId") int boardId, Model model) {
        model.addAttribute("post", new PostDTO());
        model.addAttribute("boardId", boardId);
        return "posts/newPost"; // 새 게시글 작성 페이지
    }

    @GetMapping("/{postId}")
    public String getPostDetailsPage(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, Model model) {
        PostDTO post = postService.getPostById(postId);
        model.addAttribute("post", post);
        model.addAttribute("boardId", boardId);
        //return "posts/postDetails"; // 게시글 상세 페이지
        return "postWithComments";
    }

    @GetMapping("/{postId}/edit")
    public String getEditPostPage(@PathVariable("postId") int postId, @PathVariable("boardId") int boardId, Model model) {
        PostDTO post = postService.getPostById(postId);
        model.addAttribute("post", post);
        model.addAttribute("boardId", boardId);
        //return "posts/editPost"; // 게시글 수정 페이지
        return "posts/updatePost-form";
    }
}
