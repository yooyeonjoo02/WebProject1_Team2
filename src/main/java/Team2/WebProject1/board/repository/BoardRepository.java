package Team2.WebProject1.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // 삭제해도 될듯

import Team2.WebProject1.board.entity.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Integer> {
}