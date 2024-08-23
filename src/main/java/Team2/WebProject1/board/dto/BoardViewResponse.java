package Team2.WebProject1.board.dto;

import Team2.WebProject1.board.entity.Board;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
public class BoardViewResponse {
    // id, title, content;

    private int id;
    private String title;
    private String content;
    private LocalDateTime createdAt;

    public BoardViewResponse(Board board) {
        this.id = board.getBoardId();
        this.title = board.getBrdName();
        this.content = board.getBrdIntro();
        this.createdAt = board.getBrdDate();
    }
}