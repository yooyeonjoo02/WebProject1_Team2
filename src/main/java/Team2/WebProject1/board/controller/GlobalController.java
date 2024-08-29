package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.BoardResponseDTO;
import Team2.WebProject1.board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class GlobalController {

    private final BoardService boardService;

    @Autowired
    public GlobalController(BoardService boardService) {
        this.boardService = boardService;
    }

    @ModelAttribute("boardList")
    public List<BoardResponseDTO> populateBoards() {
        return boardService.getAllBoards();
    }
}
