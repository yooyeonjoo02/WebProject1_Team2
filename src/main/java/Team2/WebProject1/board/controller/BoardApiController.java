/*package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.BoardRequestDTO;
import Team2.WebProject1.board.dto.BoardResponseDTO;
import Team2.WebProject1.board.service.BoardService;
import Team2.WebProject1.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardApiController {

    @Autowired
    private BoardService boardService;

    @PostMapping
    public ResponseEntity<BoardResponseDTO> createBoard(@RequestBody BoardRequestDTO boardRequestDTO, @AuthenticationPrincipal User currentUser) {
        boardRequestDTO.setUsrId(currentUser.getUsrId());
        boardRequestDTO.setUsrName(currentUser.getUsrName());

        BoardResponseDTO savedBoard = boardService.createBoard(boardRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBoard);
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
