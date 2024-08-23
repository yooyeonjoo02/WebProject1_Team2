package Team2.WebProject1.comments.mapper;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.user.entity.User;

public class CommentsMapper {

    public static Comments toEntity(CommentsDTO commentDTO, User user, Post post) {
        return Comments.builder()
                .commentId(commentDTO.getCommentId())
                .content(commentDTO.getContent())
                .date(commentDTO.getDate())
                .registration(commentDTO.isRegistration())
                .user(user)  // User 객체를 바로 설정
                .post(post)
                .build();
    }

    public static CommentsDTO toDTO(Comments comment) {
        return CommentsDTO.builder()
                .commentId(comment.getCommentId())
                .content(comment.getContent())
                .date(comment.getDate())
                .registration(comment.isRegistration())
                .usrId(comment.getUser().getUsrId())  // User에서 usrId만 가져옴
                .postId(comment.getPost().getPostId()) //postid
                .build();
    }
}
