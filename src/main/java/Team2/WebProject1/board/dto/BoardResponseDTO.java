package Team2.WebProject1.board.dto;


import Team2.WebProject1.board.entity.Board;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardResponseDTO {

    private int boardId;
    private String brdName;
    private String brdIntro;
    private LocalDateTime brdDate;
    private int usrId;
    private String usrName;

    // Board 엔티티를 받아서 초기화하는 생성자
    public BoardResponseDTO(Board board) {
        this.boardId = board.getBoardId();
        this.brdName = board.getBrdName();
        this.brdIntro = board.getBrdIntro();
        this.brdDate = board.getBrdDate();
        this.usrId = board.getUser().getUsrId(); // 여기서 usrId를 가져옵니다.
        this.usrName = board.getUser().getUsrName(); // 여기서 usrName을 가져옵니다.
    }
}