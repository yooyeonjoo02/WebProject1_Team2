package Team2.WebProject1.board.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BoardRequestDto {
    private String brdName; // 게시판 이름, 사용자가 설정한 게시판 이름
    private String brdIntro; // 게시판 소개
    private int usrId; // 게시판을 만든 사용자의 Id
}