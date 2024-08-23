package Team2.WebProject1.post.dto;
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
}
