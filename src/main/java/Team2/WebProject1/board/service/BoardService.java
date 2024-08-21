package Team2.WebProject1.board.service;

import Team2.WebProject1.board.repository.BoardRepository;
import Team2.WebProject1.board.entity.Board;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BoardService {

    private final BoardRepository boardRepository;

    @Autowired
    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public List<Board> getBoardsByUserId(int usrId) {
        return boardRepository.findByUsrId(usrId);
    }

    public Board getBoardById(int boardId) {
        return boardRepository.findById(boardId).orElseThrow(() -> new RuntimeException("게시판을 찾을 수 없음"));
    }

    // 게시판 생성
    public Board createBoard(Board board) {
        board.setBrdDate(LocalDateTime.now());
        return boardRepository.save(board);
    }

    // 게시판 수정
    public Board updateBoard(int boardId, Board boardDetails) {
        Board board = getBoardById(boardId);
        board.setBrdName(boardDetails.getBrdName());
        board.setBrdIntro(boardDetails.getBrdIntro());
        return boardRepository.save(board);
    }

    // 게시판 삭제
    public void deleteBoard(int boardId) {
        Board board = getBoardById(boardId);
        boardRepository.delete(board);
    }
}