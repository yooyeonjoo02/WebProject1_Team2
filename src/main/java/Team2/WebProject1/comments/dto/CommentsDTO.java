package Team2.WebProject1.comments.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor // 기본 생성자 추가
@AllArgsConstructor // 모든 필드를 포함한 생성자 추가
public class CommentsDTO {

    private int commentId;
    private String content;
    private LocalDateTime date;
    private boolean registration;
}
