package Team2.WebProject1.comments.service;

import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.comments.repository.CommentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentsService {

    private final CommentsRepository commentsRepository;
    @Autowired
    public CommentsService(CommentsRepository commentsRepository) {
        this.commentsRepository = commentsRepository;
    }

    public List<Comments> getAllComments() {
        return commentsRepository.findAll();
    }

    public Comments getCommentById(int id) {
        Optional<Comments> comment = commentsRepository.findById(id);
        return comment.orElse(null);
    }

    public Comments saveComment(Comments comment) {
        return commentsRepository.save(comment);
    }

    public Comments updateComment(int id, Comments commentDetails) {
        return commentsRepository.findById(id).map(comment -> {
            comment.setContent(commentDetails.getContent());
            comment.setDate(commentDetails.getDate());
            comment.setRegistration(commentDetails.isRegistration());
            return commentsRepository.save(comment);
        }).orElse(null);
    }

    public boolean deleteComment(int id) {
        return commentsRepository.findById(id).map(comment -> {
            commentsRepository.delete(comment);
            return true;
        }).orElse(false);
    }
}
