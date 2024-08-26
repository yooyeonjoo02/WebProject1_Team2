package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.BoardRequestDTO;
import Team2.WebProject1.board.dto.BoardResponseDTO;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.service.BoardService;
import Team2.WebProject1.user.dto.UserDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/boards")
public class BoardController {

    @Autowired
    private BoardService boardService;

    // 게시판 생성 페이지 이동
    @GetMapping("/create")
    public String createBoardForm(Model model, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/users/login"; // 로그인 페이지로 리다이렉트
        }

        model.addAttribute("boardRequestDTO", new BoardRequestDTO());
        return "board/board-create";  // 게시판 생성 폼 페이지로 이동
    }

    // 게시판 생성
    /*@PostMapping("/create")
    public String createBoard(@ModelAttribute BoardRequestDTO boardRequestDTO, HttpSession session, RedirectAttributes redirectAttributes) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/boards";
        }

        boardRequestDTO.setUsrId(loggedInUser.getUsrId());
        boardRequestDTO.setUsrName(loggedInUser.getUsrName());

        boardService.createBoard(boardRequestDTO);

        redirectAttributes.addFlashAttribute("successMessage", "Board created successfully!");
        return "redirect:/boards";
    }*/

    @PostMapping("/create")
    public ResponseEntity<String> createBoard(@RequestBody BoardRequestDTO boardRequestDTO, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return ResponseEntity.status(401).body("게시판 작성을 위해서 로그인을 하세요.");
        }

        // brdName이 null이거나 빈 문자열인 경우 오류를 반환
        if (boardRequestDTO.getBrdName() == null || boardRequestDTO.getBrdName().trim().isEmpty()) {
            return ResponseEntity.status(400).body("게시판 이름은 필수입니다.");
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        boardRequestDTO.setUsrId(loggedInUser.getUsrId());
        boardRequestDTO.setUsrName(loggedInUser.getUsrName());

        boardService.createBoard(boardRequestDTO);
        return ResponseEntity.ok("게시판 생성이 성공했습니다.");
    }


    // 모든 게시판 목록 조회
    /*@GetMapping
    public String getAllBoards(Model model) {
        List<BoardResponseDTO> boards = boardService.getAllBoards();
        model.addAttribute("boards", boards);
        return "board/board-list";  // "board-list.html"을 반환하여 모든 게시판 목록을 표시
    }*/

    @GetMapping
    public String getAllBoards(Model model) {
        List<BoardResponseDTO> boardList = boardService.getAllBoards();
        model.addAttribute("boardList", boardList);
        return "board/board-list"; // 실제 사용 중인 템플릿 이름으로 교체하세요
    }

    // 특정 게시판 조회
    @GetMapping("/{boardId}")
    public String getBoardById(@PathVariable("boardId") int boardId, Model model) {
        BoardResponseDTO board = boardService.getBoardById(boardId);
        model.addAttribute("board", board);
        return "board/board-detail";  // "board-detail.html"을 반환하여 특정 게시판을 표시
        //return "posts/posts";
    }

    // 게시판 수정 페이지로 이동
    @GetMapping("/{boardId}/edit")
    public String showEditBoardForm(@PathVariable("boardId") int boardId, Model model, HttpSession session, RedirectAttributes redirectAttributes) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "로그인이 필요합니다. 로그인 후 다시 시도해주세요.");
            return "redirect:/users/login"; // 로그인 페이지로 리다이렉트
        }

        BoardResponseDTO board = boardService.getBoardById(boardId);
        model.addAttribute("boardRequestDTO", board);
        return "board/board-edit";
    }

    // 게시판 수정
    @PostMapping("/{boardId}/edit")
    public String updateBoard(@PathVariable("boardId") int boardId, @ModelAttribute BoardRequestDTO requestDTO, Model model, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/users/login"; // 로그인 페이지로 리다이렉트
        }

        BoardResponseDTO updatedBoard = boardService.updateBoard(boardId, requestDTO);
        model.addAttribute("board", updatedBoard);
        return "redirect:/boards/" + boardId;  // 게시판 수정 후 해당 게시판 상세 페이지로 리다이렉트
    }


    // 게시판 삭제
    @PostMapping("/{boardId}/delete")
    public String deleteBoard(@PathVariable("boardId") int boardId, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/users/login"; // 로그인 페이지로 리다이렉트
        }

        boardService.deleteBoardById(boardId);
        return "redirect:/boards";  // 게시판 삭제 후 게시판 목록으로 리다이렉트
    }
}
