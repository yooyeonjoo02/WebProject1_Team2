/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class TennisController {

    private final PostService postService;

    @Autowired
    public TennisController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/boards/tennis")
    public String showTennisBoard(Model model) {
        List<Post> posts = postService.findPostsByBoardName("Tennis");
        model.addAttribute("posts", posts);
        return "board/board-tennis";
    }

    @GetMapping("/boards/tennis/create")
    public String createTennisPost(Model model) {
        model.addAttribute("post", new Post());
        return "board/board-tennis-create";
    }
}*/
