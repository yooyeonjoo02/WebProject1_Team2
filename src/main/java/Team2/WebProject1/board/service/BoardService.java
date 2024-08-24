package Team2.WebProject1.board.service;

import Team2.WebProject1.board.dto.AddBoardRequest;
import Team2.WebProject1.board.dto.UpdateBoardRequest;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.repository.BoardRepository;
import Team2.WebProject1.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private UserRepository userRepository; // User 엔티티를 위한 레포지토리

    public Board save(AddBoardRequest requestDTO) {
        return boardRepository.save(requestDTO.toEntity());
    }

    public List<Board> findAll() {
        return boardRepository.findAll();
    }

    public Board findById(int id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(id + "를 찾을 수 없습니다."));
    }

    public void delete(int id) {
        boardRepository.deleteById(id);
    }

    @Transactional
    public Board update(int id, UpdateBoardRequest request) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found : " + id));

        board.update(request.getTitle(), request.getContent());

        return board;
    }

    /*@Transactional
    public BoardResponseDTO createBoard(BoardRequestDTO requestDTO) {
        User user = userRepository.findById(requestDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("유효하지 않은 사용자입니다."));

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
                .orElseThrow(() -> new IllegalArgumentException(id +"ID로 게시판을 찾을 수 없습니다."));
        return mapToResponseDTO(board);
    }

    @Transactional
    public BoardResponseDTO updateBoard(int id, BoardRequestDTO requestDTO) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(id +"ID로 게시판을 찾을 수 없습니다."));

        User user = userRepository.findById(requestDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("유효하지 않은 사용자입니다."));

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
            throw new IllegalArgumentException(id +"ID로 게시판을 찾을 수 없습니다.");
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
    }*/

}
