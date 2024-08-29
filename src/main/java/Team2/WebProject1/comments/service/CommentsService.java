package Team2.WebProject1.comments.service;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.comments.mapper.CommentsMapper;
import Team2.WebProject1.comments.repository.CommentsRepository;
import Team2.WebProject1.posts.entity.Post;
import Team2.WebProject1.posts.repository.PostRepository;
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
    private final PostRepository postRepository;

    @Autowired
    public CommentsService(CommentsRepository commentsRepository, UserRepository userRepository, PostRepository postRepository) {
        this.commentsRepository = commentsRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }
    // 사용자 이름 조회 메서드
    public String getUserNameByUsrId(int usrId) {
        return userRepository.findUsrNameByUsrId(usrId).orElse("Unknown User");
    }
    public List<CommentsDTO> getAllComments() {
        return commentsRepository.findAll().stream()
                .map(CommentsMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<CommentsDTO> getAllCommentsByPostId(int postId) {
        return commentsRepository.findByPost_PostId(postId).stream()
                .map(CommentsMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CommentsDTO getCommentById(int id) {
        return commentsRepository.findById(id)
                .map(CommentsMapper::toDTO)
                .orElse(null);
    }

    public CommentsDTO saveComment(CommentsDTO commentDTO) {
        // 유저 조회
        User user = userRepository.findById(commentDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        // 게시글 조회
        Post post = postRepository.findById(commentDTO.getPostId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid post ID"));

        // Comment 엔티티 생성
        Comments comment = CommentsMapper.toEntity(commentDTO, user, post); // user와 post를 함께 전달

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
