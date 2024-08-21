package Team2.WebProject1.board.repository;

import Team2.WebProject1.board.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Integer> {
    List<Board> findByUsrId(int usrId);
}
