package Team2.WebProject1.post.dto;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.user.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDTO {

    private int postId;
    private String postName;
    private String postContent;
    private LocalDateTime postDate;
    private LocalDateTime postUpdated;
    private User user;
    private Board board;
}