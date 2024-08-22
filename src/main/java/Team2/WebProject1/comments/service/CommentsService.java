package Team2.WebProject1.comments.service;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.comments.mapper.CommentsMapper;
import Team2.WebProject1.comments.repository.CommentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentsService {

    private final CommentsRepository commentsRepository;

    @Autowired
    public CommentsService(CommentsRepository commentsRepository) {
        this.commentsRepository = commentsRepository;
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
        Comments comment = CommentsMapper.toEntity(commentDTO);
        return CommentsMapper.toDTO(commentsRepository.save(comment));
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
