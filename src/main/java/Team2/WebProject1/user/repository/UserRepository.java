package Team2.WebProject1.user.repository;

import Team2.WebProject1.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // 이메일을 기준으로 유저를 찾는 메서드
    Optional<User> findByUsrEmail(String usrEmail);
    //로그인을 위한 메서드
    Optional<User> findByUsrEmailAndUsrPassword(String email, String password);
    @Query("SELECT u.usrName FROM User u WHERE u.usrId = :usrId")
    Optional<String> findUsrNameByUsrId(@Param("usrId") int usrId);
}

