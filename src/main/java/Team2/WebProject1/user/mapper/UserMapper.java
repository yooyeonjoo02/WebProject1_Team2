package Team2.WebProject1.user.mapper;

import Team2.WebProject1.user.dto.UserDTO;
import Team2.WebProject1.user.entity.User;

public class UserMapper {

    // User 엔티티를 UserDTO로 변환
    public static UserDTO toDTO(User user) {
        return UserDTO.builder()
                .usrId(user.getUsrId())
                .usrEmail(user.getUsrEmail())
                .usrPassword(user.getUsrPassword())  // 비밀번호 매핑
                .usrName(user.getUsrName())
                .usrPhone(user.getUsrPhone())
                .usrSports(user.getUsrSports())
                .build();
    }

    // UserDTO를 User 엔티티로 변환
    public static User toEntity(UserDTO userDTO) {
        return User.builder()
                .usrId(userDTO.getUsrId())
                .usrEmail(userDTO.getUsrEmail())
                .usrPassword(userDTO.getUsrPassword())  // 비밀번호 매핑
                .usrName(userDTO.getUsrName())
                .usrPhone(userDTO.getUsrPhone())
                .usrSports(userDTO.getUsrSports())
                .build();
    }
}