package Team2.WebProject1.board.entity;

import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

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
    private int boardId;

    @Column(name = "brd_name", nullable = false, length = 50)
    private String brdName;

    @Column(name = "brd_intro", nullable = false, length = 255)
    private String brdIntro;

    @Column(name = "brd_date", nullable = false)
    private LocalDateTime brdDate;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user; // User 엔티티와의 관계
}
