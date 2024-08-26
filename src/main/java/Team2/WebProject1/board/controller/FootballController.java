/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class FootballController {

    private final PostService postService;

    @Autowired
    public FootballController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/boards/football")
    public String showTennisBoard(Model model) {
        List<Post> posts = postService.findPostsByBoardName("Football");
        model.addAttribute("posts", posts);
        return "board/board-football";
    }

    @GetMapping("/boards/football/create")
    public String createTennisPost(Model model) {
        model.addAttribute("post", new Post());
        return "board/board-football-create";
    }
}*/
