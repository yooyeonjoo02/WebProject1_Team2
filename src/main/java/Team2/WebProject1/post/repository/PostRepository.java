package Team2.WebProject1.post.repository;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    // 특정 게시판의 모든 게시물 가져오기
    List<Post> findByBoard_BoardId(int boardId);
    //List<Post> findByBoardAndId(int boardId, int postId);


    // 특정 게시판의 특정 게시물 가져오기
    List<Post> findByBoardAndPostId(Board board, int postId);

    // 특정 사용자 ID로 게시물 가져오기
    List<Post> findByUser_UsrId(int usrId);

    // 8/24 18시 추가
    List<Post> findByBoard_BrdName(String brdName);


//    // 특정 게시판의 특정 게시물 가져오기
//    Optional<Post> findByBoardIdAndId(int boardId, int postId);
}

