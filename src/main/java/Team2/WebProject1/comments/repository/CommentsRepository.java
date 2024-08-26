package Team2.WebProject1.comments.repository;

import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.posts.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentsRepository extends JpaRepository<Comments, Integer> {

    // 특정 게시글에 대한 모든 댓글을 조회하는 메서드 정의
    List<Comments> findByPost_PostId(int postId);
    //List<Post> deleteByPostId(int postId);
    // 특정 postId 값을 가진 모든 댓글 삭제
    void deleteByPost_PostId(int postId);
}
