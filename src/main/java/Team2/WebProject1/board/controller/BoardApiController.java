package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.dto.AddBoardRequest;
//import Team2.WebProject1.board.dto.BoardRequestDTO;
import Team2.WebProject1.board.dto.BoardResponse;
import Team2.WebProject1.board.dto.UpdateBoardRequest;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.service.BoardService;
import Team2.WebProject1.user.dto.UserDTO;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class BoardApiController {

    @Autowired
    private BoardService boardService;


    // todo 08/22 15:53 createBoard 수정
    @PostMapping("/api/boards")
    public ResponseEntity<Board> createBoard(@RequestBody AddBoardRequest request) {
        Board savedBoard = boardService.save(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBoard);
    }


    // 모든 게시판 조회
    @GetMapping("/api/boards")
    public ResponseEntity<List<BoardResponse>> getAllBoard() {
        List<BoardResponse> boards = boardService.findAll()
                .stream()
                .map(BoardResponse::new)
                .toList();

        return ResponseEntity.ok()
                .body(boards);
    }

    @GetMapping("/api/boards/{id}")
    public ResponseEntity<BoardResponse> getBoardById(@PathVariable("id") int id) {
        Board board = boardService.findById(id);

        return ResponseEntity.ok()
                .body(new BoardResponse(board));
    }

    @PutMapping("/api/boards/{id}")
    public ResponseEntity<Board> updateBoard(@PathVariable("id") int id,
                                                 @RequestBody UpdateBoardRequest request) {
        Board updatedBoard = boardService.update(id, request);

        return ResponseEntity.ok()
                .body(updatedBoard);
    }

    @DeleteMapping("/api/boards/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable("id") int id) {
        boardService.delete(id);

        return ResponseEntity.ok()
                .build();
    }
}