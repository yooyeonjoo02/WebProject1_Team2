package Team2.WebProject1.board.service;

import Team2.WebProject1.board.dto.BoardRequestDTO;
import Team2.WebProject1.board.dto.BoardResponseDTO;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.repository.BoardRepository;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private UserRepository userRepository;

    // 게시판 생성
    public void createBoard(BoardRequestDTO boardRequestDTO) {
        // 유저 정보를 가져와서 게시판을 생성
        Optional<User> userOptional = userRepository.findById(boardRequestDTO.getUsrId());
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            Board board = Board.builder()
                    .brdName(boardRequestDTO.getBrdName())
                    .brdIntro(boardRequestDTO.getBrdIntro())
                    .brdDate(boardRequestDTO.getBrdDate())
                    .user(user)
                    .build();
            boardRepository.save(board);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    // 모든 게시판 조회
    public List<BoardResponseDTO> getAllBoards() {
        List<Board> boards = boardRepository.findAll();
        return boards.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private BoardResponseDTO convertToDTO(Board board) {
        return BoardResponseDTO.builder()
                .boardId(board.getBoardId())
                .brdName(board.getBrdName())
                .brdIntro(board.getBrdIntro())
                .brdDate(board.getBrdDate())
                .usrName(board.getUser().getUsrName())
                .build();
    }

    // 특정 게시판 조회
    public BoardResponseDTO getBoardById(int id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        return new BoardResponseDTO(board);
    }

    // 게시판 수정
    public BoardResponseDTO updateBoard(int id, BoardRequestDTO requestDTO) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));

        board.setBrdName(requestDTO.getBrdName());
        board.setBrdIntro(requestDTO.getBrdIntro());
        board.setBrdDate(requestDTO.getBrdDate());
        boardRepository.save(board);

        return new BoardResponseDTO(board);
    }

    // 게시판 삭제
    @Transactional
    public void deleteBoardById(int id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        boardRepository.delete(board);
    }

}
