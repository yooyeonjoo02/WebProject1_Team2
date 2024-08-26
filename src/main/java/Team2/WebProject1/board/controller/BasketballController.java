/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BasketballController {

    private final PostService postService;

    @Autowired
    public BasketballController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/boards/basketball")
    public String showBasketballBoard(Model model) {
        List<Post> posts = postService.findPostsByBoardName("Basketball");
        model.addAttribute("posts", posts);
        return "board/board-basketball";
    }

    @GetMapping("/boards/basketball/create")
    public String createBasketballPost(Model model) {
        model.addAttribute("post", new Post());
        return "board/board-basketball-create";
    }
}*/