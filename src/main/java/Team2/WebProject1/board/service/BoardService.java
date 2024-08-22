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
import java.util.stream.Collectors;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private UserRepository userRepository; // User 엔티티를 위한 레포지토리

    @Transactional
    public BoardResponseDTO createBoard(BoardRequestDTO requestDTO) {
        User user = userRepository.findById(requestDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        Board board = new Board();
        board.setBrdName(requestDTO.getBrdName());
        board.setBrdIntro(requestDTO.getBrdIntro());
        board.setBrdDate(requestDTO.getBrdDate());
        board.setUser(user);

        Board savedBoard = boardRepository.save(board);

        return mapToResponseDTO(savedBoard);
    }

    public List<BoardResponseDTO> getAllBoards() {
        List<Board> boards = boardRepository.findAll();
        return boards.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }

    public BoardResponseDTO getBoardById(int id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Board not found with ID: " + id));
        return mapToResponseDTO(board);
    }

    @Transactional
    public BoardResponseDTO updateBoard(int id, BoardRequestDTO requestDTO) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Board not found with ID: " + id));

        User user = userRepository.findById(requestDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        board.setBrdName(requestDTO.getBrdName());
        board.setBrdIntro(requestDTO.getBrdIntro());
        board.setBrdDate(requestDTO.getBrdDate());
        board.setUser(user);

        Board updatedBoard = boardRepository.save(board);

        return mapToResponseDTO(updatedBoard);
    }

    @Transactional
    public void deleteBoard(int id) {
        if (!boardRepository.existsById(id)) {
            throw new IllegalArgumentException("Board not found with ID: " + id);
        }
        boardRepository.deleteById(id);
    }

    private BoardResponseDTO mapToResponseDTO(Board board) {
        BoardResponseDTO responseDTO = new BoardResponseDTO();
        responseDTO.setBoardId(board.getBoardId());
        responseDTO.setBrdName(board.getBrdName());
        responseDTO.setBrdIntro(board.getBrdIntro());
        responseDTO.setBrdDate(board.getBrdDate());
        responseDTO.setUsrId(board.getUser().getUsrId());
        responseDTO.setUsrName(board.getUser().getUsrName()); // User 엔티티의 이름 등을 추가

        return responseDTO;
    }

}
