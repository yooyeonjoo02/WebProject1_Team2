package Team2.WebProject1.posts.repository;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.posts.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    // 특정 보드에 대한 모든 포스트를 조회하는 메서드 정의
//    List<Post> findByBoard_BoardId(int boardId);

    List<Post> findByBoard_BoardId(int boardId);
    //Optional<Board> findBoardByBoardId(int boardId);

    // 특정 유저에 대한 모든 포스트를 조회하는 메서드 정의
    List<Post> findByUser_UsrId(int usrId);


}
