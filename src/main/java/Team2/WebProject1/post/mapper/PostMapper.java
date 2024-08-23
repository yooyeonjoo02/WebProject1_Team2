package Team2.WebProject1.post.mapper;
import Team2.WebProject1.post.dto.PostDTO;
import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.board.entity.Board;

public class PostMapper {

    public static Post toEntity(PostDTO postDTO) {
        return Post.builder()
                .postId(postDTO.getPostId())
                .postName(postDTO.getPostName())
                .postContent(postDTO.getPostContent())
                .postDate(postDTO.getPostDate())
                .postUpdated(postDTO.getPostUpdated())
//                .postCreated(postDTO.getPostCreated())
                .user(User.builder().usrId(postDTO.getUsrId()).build())  // usrId를 User로 변환
//                .board(Board.builder().boardId(postDTO.getBoardId()).build())
                .build();
    }

    public static PostDTO toDTO(Post post) {
        return PostDTO.builder()
                .postId(post.getPostId())
                .postName(post.getPostName())
                .postContent(post.getPostContent())
                .postDate(post.getPostDate())
                .postUpdated(post.getPostUpdated())
//                .postCreated(post.getPostCreated())
                .usrId(post.getUser().getUsrId())  // User에서 usrId만 가져옴
                .boardId(post.getBoard().getBoardId())
                .build();
    }
}
