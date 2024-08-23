package Team2.WebProject1.board.dto;


import Team2.WebProject1.board.entity.Board;
import lombok.Getter;


import java.time.LocalDateTime;

@Getter
public class BoardResponse {

    private int boardId;
    private String brdName;
    private String brdIntro;
    private LocalDateTime brdDate;
    private int usrId; // User 엔티티의 ID
    private String usrName;

    public BoardResponse(Board board) {
        this.brdName = board.getBrdName();
        this.brdIntro = board.getBrdIntro();
    }

}


