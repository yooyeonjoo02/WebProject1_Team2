package Team2.WebProject1.user.repository;

import Team2.WebProject1.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositoryImpl extends JpaRepository<User, Integer> {

    // 이메일을 기준으로 유저를 찾는 메서드
    Optional<User> findByUsrEmail(String usrEmail);

    // 기본적으로 JpaRepository가 findById, save, deleteById 등의 메서드를 제공합니다.
}