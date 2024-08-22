package Team2.WebProject1.comments.mapper;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;

public class CommentsMapper {

    public static Comments toEntity(CommentsDTO commentDTO) {
        return Comments.builder()
                .commentId(commentDTO.getCommentId())
                .content(commentDTO.getContent())
                .date(commentDTO.getDate())
                .registration(commentDTO.isRegistration())
                .build();
    }

    public static CommentsDTO toDTO(Comments comment) {
        return CommentsDTO.builder()
                .commentId(comment.getCommentId())
                .content(comment.getContent())
                .date(comment.getDate())
                .registration(comment.isRegistration())
                .build();
    }
}
