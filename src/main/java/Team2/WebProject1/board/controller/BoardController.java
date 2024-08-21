package Team2.WebProject1.board.controller;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/boards")
public class BoardController {

    private final BoardService boardService;

    @Autowired
    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    // 특정 사용자의 모든 게시판을 가져오기
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Board>> getBoardsByUserId(@PathVariable int userId) {
        List<Board> boards = boardService.getBoardsByUserId(userId);
        return ResponseEntity.ok(boards);
    }

    // 특정 ID의 게시판 가져오기
    @GetMapping("/{boardId}")
    public ResponseEntity<Board> getBoardById(@PathVariable int boardId) {
        Board board = boardService.getBoardById(boardId);
        return ResponseEntity.ok(board);
    }

    // 새로운 게시판 생성하기
    @PostMapping
    public ResponseEntity<Board> createBoard(@RequestBody Board board) {
        Board createdBoard = boardService.createBoard(board);
        return ResponseEntity.ok(createdBoard);
    }

    // 특정 ID의 게시판 업데이트하기
    @PutMapping("/{boardId}")
    public ResponseEntity<Board> updateBoard(@PathVariable int boardId, @RequestBody Board boardDetails) {
        Board updatedBoard = boardService.updateBoard(boardId, boardDetails);
        return ResponseEntity.ok(updatedBoard);
    }

    // 특정 ID의 게시판 삭제하기
    @DeleteMapping("/{boardId}")
    public ResponseEntity<Void> deleteBoard(@PathVariable int boardId) {
        boardService.deleteBoard(boardId);
        return ResponseEntity.noContent().build();
    }
}