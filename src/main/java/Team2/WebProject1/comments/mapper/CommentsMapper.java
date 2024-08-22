package Team2.WebProject1.comments.mapper;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.mapper.UserMapper;

public class CommentsMapper {

    public static Comments toEntity(CommentsDTO commentDTO) {
        return Comments.builder()
                .commentId(commentDTO.getCommentId())
                .content(commentDTO.getContent())
                .date(commentDTO.getDate())
                .registration(commentDTO.isRegistration())
                .user(User.builder().usrId(commentDTO.getUsrId()).build())  // usrId를 User로 변환
                .build();
    }

    public static CommentsDTO toDTO(Comments comment) {
        return CommentsDTO.builder()
                .commentId(comment.getCommentId())
                .content(comment.getContent())
                .date(comment.getDate())
                .registration(comment.isRegistration())
                .usrId(comment.getUser().getUsrId())  // User에서 usrId만 가져옴
                .build();
    }
}
