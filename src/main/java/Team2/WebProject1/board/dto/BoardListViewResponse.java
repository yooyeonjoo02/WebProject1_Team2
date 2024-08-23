package Team2.WebProject1.board.dto;

import Team2.WebProject1.board.entity.Board;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class BoardListViewResponse {
    // id, title, content;

    private final int id;
    private final String title;
    private final String content;
    private final LocalDateTime createdAt;

    public BoardListViewResponse(Board board) {
        this.id = board.getBoardId();
        this.title = board.getBrdName();
        this.content = board.getBrdIntro();
        this.createdAt = board.getBrdDate();
    }
}
// boardId; // id
//
//    @Column(name = "brd_name", nullable = false, length = 50)
//    private String brdName; // title
//
//    @Column(name = "brd_intro", nullable = false, length = 255)
//    private String brdIntro; // content
//
//    @Column(name = "brd_date", nullable = false)
//    private LocalDateTime brdDate;
//
//    @ManyToOne
//    @JoinColumn(name = "usr_id", nullable = false)
//    private User user;