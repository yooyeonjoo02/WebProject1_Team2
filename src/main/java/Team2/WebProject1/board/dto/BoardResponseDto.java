package Team2.WebProject1.board.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BoardResponseDto {
    private int boardId; // 각 게시판의 고유 Id, 각 게시판을 식별하는데 사용
    private String brdName; // 게시판 이름, 사용자가 설정한 게시판 이름
    private String brdIntro; // 게시판 소개
    private LocalDateTime brdDate; // 게시판이 생성된 날짜 및 시간
    private int usrId; // 게시판을 만든 사용자의 Id
}