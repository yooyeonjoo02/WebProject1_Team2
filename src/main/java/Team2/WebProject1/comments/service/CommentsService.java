package Team2.WebProject1.comments.service;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.comments.mapper.CommentsMapper;
import Team2.WebProject1.comments.repository.CommentsRepository;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentsService {

    private final CommentsRepository commentsRepository;
    private final UserRepository userRepository;

    @Autowired
    public CommentsService(CommentsRepository commentsRepository, UserRepository userRepository) {
        this.commentsRepository = commentsRepository;
        this.userRepository = userRepository;
    }

    public List<CommentsDTO> getAllComments() {
        return commentsRepository.findAll().stream()
                .map(CommentsMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CommentsDTO getCommentById(int id) {
        return commentsRepository.findById(id)
                .map(CommentsMapper::toDTO)
                .orElse(null);
    }

    public CommentsDTO saveComment(CommentsDTO commentDTO) {
        // 세션에서 usrId를 가져오고, 이를 통해 User 객체를 조회
        User user = userRepository.findById(commentDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        // User 엔티티와 연결된 Comment 엔티티를 생성
        Comments comment = CommentsMapper.toEntity(commentDTO, user);

        // 저장
        Comments savedComment = commentsRepository.save(comment);
        return CommentsMapper.toDTO(savedComment);
    }


    public CommentsDTO updateComment(int id, CommentsDTO commentDetails) {
        return commentsRepository.findById(id).map(comment -> {
            comment.setContent(commentDetails.getContent());
            comment.setDate(commentDetails.getDate());
            comment.setRegistration(commentDetails.isRegistration());
            return CommentsMapper.toDTO(commentsRepository.save(comment));
        }).orElse(null);
    }

    public boolean deleteComment(int id) {
        return commentsRepository.findById(id).map(comment -> {
            commentsRepository.delete(comment);
            return true;
        }).orElse(false);
    }
}
