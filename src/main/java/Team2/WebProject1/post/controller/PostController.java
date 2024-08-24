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
//    // 모든 게시글 가져오기
//    @GetMapping
//    public List<PostDTO> getAllPosts() {
//        return postService.getAllPosts();
//    }

    // boardId로 게시글 가져오기
    @GetMapping("/boards/{boardId}/posts")
    public List<PostDTO> getAllPostsByBoardId(@PathVariable("boardId") int boardId) {
        return postService.getAllPostsByBoardId(boardId);
    }
//
//    // 게시판에 있는 특정 게시글 가져오기
//    @GetMapping("/boards/{boardId}/posts/{postId}")
//    public ResponseEntity<PostDTO> getPostById(@PathVariable("boardId") int boardId, @PathVariable("postId") int postId) {
//        PostDTO post = postService.getPostById(boardId, postId);
//        if (post != null) {
//            return ResponseEntity.ok(post);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }

//    // 특정 게시글 가져오기
//    @GetMapping("/{postId}")
//    public ResponseEntity<PostDTO> getPostById(@PathVariable("postId") int postId) {
//        PostDTO post = postService.getPostById(postId);
//        if (post != null) {
//            return ResponseEntity.ok(post);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
    //------------------------------------------------------------------------------

//    @PostMapping("/boards/{boardId}/posts")
//    public ResponseEntity<String> createPost(@PathVariable("boardId") int boardId, @RequestBody PostDTO postDTO, HttpSession session) {
//        // 세션에서 로그인된 사용자 정보 가져오기
//        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
//
//        // 사용자가 로그인되어 있는지 확인
//        if (loggedInUser == null) {
//            // 로그인되지 않은 경우 401 Unauthorized 응답 반환
//            return ResponseEntity.status(401).body("Unauthorized: Please log in first.");
//        }
//
//        // 세션에서 가져온 유저 정보를 DTO에 설정
//        postDTO.setUsrId(loggedInUser.getUsrId());
//        //postDTO.setUsrName(loggedInUser.getUsrName());
//        postDTO.setBoardId(boardId);
//
//        // 게시글 생성 서비스 호출
//        postService.createPost(postDTO);
//
//        // 성공 메시지와 함께 200 OK 응답 반환
//        return ResponseEntity.ok("게시글이 성공적으로 생성되었습니다.");
//    }
    @PostMapping("/posts/boards/{boardId}/posts")
    public String createPost(@RequestParam String title,
                             @RequestParam String detail,
                             @PathVariable Board boardId,
                             RedirectAttributes redirectAttributes) {
        postService.savePost(title, detail, boardId);
        redirectAttributes.addFlashAttribute("message", "게시글이 성공적으로 등록되었습니다!");
        return "redirect:/some-page"; // 성공 후 이동할 페이지
    }



    //-----------------------------------------------------------------------------------------------

//    @PutMapping("/posts/update/{id}")
//    public ResponseEntity<PostDTO> updatePost(@PathVariable int id, @RequestBody PostDTO postDetails) {
//        PostDTO updatedPost = postService.updatePost(id, postDetails);
//        if (updatedPost != null) {
//            return ResponseEntity.ok(updatedPost);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @DeleteMapping("/posts/delete/{id}")
//    public ResponseEntity<Void> deletePost(@PathVariable int id) {
//        if (postService.deletePost(id)) {
//            return ResponseEntity.noContent().build();
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
    @PostMapping("/posts/update/{id}")
    public String updatePost(@PathVariable Long id, @RequestParam String title, @RequestParam String detail) {
        // Post 업데이트 로직
        return "redirect:/posts/" + id;
    }

    @PostMapping("/posts/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        // Post 삭제 로직
        return "redirect:/posts";
    }

}
