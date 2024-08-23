/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.BoardRequestDTO;
import Team2.WebProject1.board.dto.BoardResponseDTO;
import Team2.WebProject1.board.service.BoardService;
import Team2.WebProject1.user.dto.UserDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@RestController
@RequestMapping("/boards")
public class BoardController {

    @Autowired
    private BoardService boardService;


    // todo 08/22 15:53 createBoard 수정
    @PostMapping
    public ResponseEntity<String> createBoard(@RequestBody BoardRequestDTO boardRequestDTO, HttpSession session) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return ResponseEntity.status(401).body("Unauthorized: Please log in first.");  // 로그인되지 않은 경우 401 Unauthorized 응답
        }

        // 세션에서 가져온 유저 정보를 DTO에 설정
        boardRequestDTO.setUsrId(loggedInUser.getUsrId());
        boardRequestDTO.setUsrName(loggedInUser.getUsrName());

        boardService.createBoard(boardRequestDTO);
        return ResponseEntity.ok("게시판 생성이 성공했습니다.");
    }


    @GetMapping
    public ResponseEntity<List<BoardResponseDTO>> getAllBoards() {
        List<BoardResponseDTO> boards = boardService.getAllBoards();
        return ResponseEntity.ok(boards);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> getBoardById(@PathVariable int id) {
        BoardResponseDTO board = boardService.getBoardById(id);
        return ResponseEntity.ok(board);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> updateBoard(@PathVariable int id, @RequestBody BoardRequestDTO requestDTO) {
        BoardResponseDTO updatedBoard = boardService.updateBoard(id, requestDTO);
        return ResponseEntity.ok(updatedBoard);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable int id) {
        boardService.deleteBoard(id);
        return ResponseEntity.noContent().build();
    }
}*/