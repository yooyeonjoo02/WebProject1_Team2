package Team2.WebProject1.user.repository;

import Team2.WebProject1.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.List;

@Repository
public class UserRepositoryImpl {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UserRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 이메일을 기준으로 유저를 찾는 메서드
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM Users WHERE usr_email = ?";
        List<User> users = jdbcTemplate.query(sql, new Object[]{email}, new UserRowMapper());
        return users.stream().findFirst();
    }

    // ID를 기준으로 유저를 찾는 메서드
    public Optional<User> findById(int id) {
        String sql = "SELECT * FROM Users WHERE usr_id = ?";
        List<User> users = jdbcTemplate.query(sql, new Object[]{id}, new UserRowMapper());
        return users.stream().findFirst();
    }

    // 유저를 저장하는 메서드
    public int save(User user) {
        String sql = "INSERT INTO Users (usr_email, usr_pw, usr_name, usr_phone, usr_sports) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, user.getUsrEmail(), user.getUsrPassword(), user.getUsrName(), user.getUsrPhone(), user.getUsrSports());
    }

    // 유저를 업데이트하는 메서드
    public int update(User user) {
        String sql = "UPDATE Users SET usr_email = ?, usr_pw = ?, usr_name = ?, usr_phone = ?, usr_sports = ? WHERE usr_id = ?";
        return jdbcTemplate.update(sql, user.getUsrEmail(), user.getUsrPassword(), user.getUsrName(), user.getUsrPhone(), user.getUsrSports(), user.getUsrId());
    }

    // 유저를 삭제하는 메서드
    public int deleteById(int id) {
        String sql = "DELETE FROM Users WHERE usr_id = ?";
        return jdbcTemplate.update(sql, id);
    }

    // 모든 유저를 조회하는 메서드
    public List<User> findAll() {
        String sql = "SELECT * FROM Users";
        return jdbcTemplate.query(sql, new UserRowMapper());
    }

    // UserRowMapper 정의
    private static class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            return User.builder()
                    .usrId(rs.getInt("usr_id"))
                    .usrEmail(rs.getString("usr_email"))
                    .usrPassword(rs.getString("usr_pw"))
                    .usrName(rs.getString("usr_name"))
                    .usrPhone(rs.getString("usr_phone"))
                    .usrSports(rs.getString("usr_sports"))
                    .build();
        }
    }
}