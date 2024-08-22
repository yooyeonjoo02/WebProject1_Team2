package Team2.WebProject1.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Team2.WebProject1.board.entity.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Integer> {
    // 추가적인 쿼리 메소드가 필요하다면 여기서 정의할 수 있습니다.
}