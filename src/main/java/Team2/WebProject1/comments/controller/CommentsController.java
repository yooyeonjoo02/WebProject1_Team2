package Team2.WebProject1.comments.controller;

import Team2.WebProject1.comments.dto.CommentsDTO;
import Team2.WebProject1.comments.service.CommentsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentsController {

    private final CommentsService commentsService;

    public CommentsController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    @GetMapping
    public List<CommentsDTO> getAllComments() {
        return commentsService.getAllComments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentsDTO> getCommentById(@PathVariable("id") int id) {
        CommentsDTO comment = commentsService.getCommentById(id);
        if (comment != null) {
            return ResponseEntity.ok(comment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public CommentsDTO createComment(@RequestBody CommentsDTO comment) {
        return commentsService.saveComment(comment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentsDTO> updateComment(@PathVariable int id, @RequestBody CommentsDTO commentDetails) {
        CommentsDTO updatedComment = commentsService.updateComment(id, commentDetails);
        if (updatedComment != null) {
            return ResponseEntity.ok(updatedComment);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable int id) {
        if (commentsService.deleteComment(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
