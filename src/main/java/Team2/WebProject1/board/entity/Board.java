package Team2.WebProject1.board.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "board_id")
    private int boardId;

    @Column(name = "board_name", nullable = false, length = 50)
    private String brdName;

    @Column(name = "board_intro", nullable = false, length = 255)
    private String brdIntro;

    @Column(name = "board_", nullable = false)
    private LocalDateTime brdDate;

    // @ManyToOne
    // @JoinColumn(name ="user_id", nullable = false)
    // private Users userId;
}
