package Team2.WebProject1.board.entity;

import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "board_id")
    private int boardId; // id

    @Column(name = "brd_name", nullable = false, length = 50)
    private String brdName; // title

    @Column(name = "brd_intro", nullable = false, length = 255)
    private String brdIntro; // content

    @Column(name = "brd_date", nullable = false)
    private LocalDateTime brdDate;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user; // User 엔티티와의 관계

    @Builder
    public Board(String title, String content) {
        this.brdName = title;
        this.brdIntro = content;
    }

    public void update(String title, String content) {
        this.brdName = title;
        this.brdIntro = content;
    }
}
