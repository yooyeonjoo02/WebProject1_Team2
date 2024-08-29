package Team2.WebProject1.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String redirectToBoards() {
        return "redirect:/boards"; // 루트 경로로 접근 시 /boards로 리다이렉트
    }
}
