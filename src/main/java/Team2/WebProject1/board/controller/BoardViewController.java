package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.*;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.service.BoardService;
import Team2.WebProject1.user.dto.UserDTO;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
// @RestController 안돼서 대체
@Controller
public class BoardViewController {
    private final BoardService boardService;

    @GetMapping("/boards")
    public ResponseEntity<List<BoardResponse>> findAllBoards() {
        List<BoardResponse> boards = boardService.findAll().stream().map(BoardResponse::new).toList();

        return ResponseEntity.ok()
                .body(boards);
    }

    @GetMapping("/boards/{id}")
    public String getBoardById(@PathVariable("id") Integer id, Model model) {
        Board board = boardService.findById(id);

        model.addAttribute("board", new BoardListViewResponse(board));
        return "board";
    }

    @GetMapping("/boards/create")
    public String createBoard(@RequestParam(required = false, name = "id") Integer id, Model model) {
        if (id == null) {
            model.addAttribute("board", new BoardViewResponse());
        } else {
            Board board = boardService.findById(id);
            model.addAttribute("board", new BoardViewResponse(board));
        }
        return "board/board-create";
    }
}
    /*@GetMapping("/boards/create")
    public String createBoard(@RequestParam(required = false, name = "id") String id, Model model) {
        Integer boardId = null;

        try {
            if (id != null) {
                boardId = Integer.parseInt(id);  // 문자열을 Integer로 변환 시도
            }
        } catch (NumberFormatException e) {
            // id가 숫자가 아니면 예외 처리
            model.addAttribute("error", "Invalid board ID");
            return "error";  // 오류 페이지로 리다이렉트 또는 기본 폼으로 리턴
        }

        if (boardId == null) {
            model.addAttribute("board", new BoardViewResponse());
        } else {
            Board board = boardService.findById(boardId);
            model.addAttribute("board", new BoardViewResponse(board));
        }

        return "board/create";
    }
}*/




    /*@PutMapping("/boards/update/{id}")
    public String updateBoard(@PathVariable("id") int id, @ModelAttribute BoardRequestDTO boardRequestDTO, HttpSession session) {

    }

    @DeleteMapping("/boards/delete/{id}")
    public String deleteBoard(@PathVariable("id") int id, HttpSession session) {

    }*/






    /*@PutMapping("/boards/update/{id}")
    public String updateBoard(@PathVariable int id, @ModelAttribute BoardRequestDTO boardRequestDTO, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";  // 로그인 페이지로 리다이렉트
        }

        // 기존 보드 정보를 가져와서 업데이트합니다.
        BoardResponse existingBoard = boardService.
        if (existingBoard == null) {
            return "redirect:/boards";  // 보드가 없으면 보드 목록으로 리다이렉트
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        boardRequestDTO.setUsrId(loggedInUser.getUsrId());
        boardRequestDTO.setUsrName(loggedInUser.getUsrName());

        // 보드 업데이트 수행
        boardService.updateBoard(id, boardRequestDTO);

        return "redirect:/boards";  // 업데이트 후 보드 목록 페이지로 리다이렉트
    }

    @DeleteMapping("/boards/delete/{id}")
    public String deleteBoard(@PathVariable int id, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";  // 로그인 페이지로 리다이렉트
        }

        // 보드 삭제 수행
        boardService.deleteBoard(id);

        return "redirect:/boards";  // 삭제 후 보드 목록 페이지로 리다이렉트
    }*/