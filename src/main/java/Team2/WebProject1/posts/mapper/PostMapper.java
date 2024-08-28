package Team2.WebProject1.posts.mapper;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.entity.Post;
import Team2.WebProject1.user.entity.User;

public class PostMapper {

    public static Post toEntity(PostDTO postDTO, User user, Board board) {
        return Post.builder()
                .postId(postDTO.getPostId())
                .postName(postDTO.getPostName())
                .postContent(postDTO.getPostContent())
                .postDate(postDTO.getPostDate())
                .postUpdated(postDTO.getPostUpdated())
                .user(user)
                .board(board)
                .build();
    }

    public static PostDTO toDTO(Post post) {
        return PostDTO.builder()
                .postId(post.getPostId())
                .postName(post.getPostName())
                .postContent(post.getPostContent())
                .postDate(post.getPostDate())
                .postUpdated(post.getPostUpdated())
                .usrId(post.getUser().getUsrId())
                .boardId(post.getBoard().getBoardId())
                .brdName(post.getBoard().getBrdName())
                .build();
    }
}
