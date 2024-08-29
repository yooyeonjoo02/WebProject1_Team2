package Team2.WebProject1.board.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BoardRequestDTO {

    private String brdName;  // 게시판 제목
    private String brdIntro; // 게시판 소개
    private int usrId;      // 사용자 ID (로그인된 사용자)
    private String usrName;// 사용자 이름 (로그인된 사용자)
    private LocalDateTime brdDate;
}
