package Team2.WebProject1.board.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BoardResponseDTO {

    private int boardId;
    private String brdName;
    private String brdIntro;
    private LocalDateTime brdDate;
    private int usrId; // User 엔티티의 ID
    private String usrName;

}

