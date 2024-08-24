package Team2.WebProject1.post.dto;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.post.entity.Post;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {


    private int postId;
    private String postName;
    private String postContent;
    private LocalDateTime postDate;
    private LocalDateTime postUpdated;
//    private LocalDateTime postCreated;
    private int usrId;  // User ID만 포함
    private int boardId;
    //private String usrPassword;

    public PostDTO(Post post) {
        this.postId = post.getPostId();
        this.postName = post.getPostName();
        this.postContent = post.getPostContent();
        this.postDate = post.getPostDate();
        this.postUpdated = post.getPostUpdated();
        this.usrId = post.getUser().getUsrId();
        this.boardId = post.getBoard().getBoardId();
    }
}
