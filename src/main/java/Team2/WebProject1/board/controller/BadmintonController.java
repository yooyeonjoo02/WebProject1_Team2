/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BadmintonController {

    private final PostService postService;

    @Autowired
    public BadmintonController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/boards/badminton")
    public String showBadmintonBoard(Model model) {
        List<Post> posts = postService.findPostsByBoardName("Badminton");
        model.addAttribute("posts", posts);
        return "board/board-badminton";
    }

    @GetMapping("/boards/badminton/create")
    public String createBadmintonPost(Model model) {
        model.addAttribute("post", new Post());
        return "board/board-badminton-create";
    }
}*/
