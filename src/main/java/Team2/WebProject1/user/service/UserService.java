package Team2.WebProject1.user.service;

import Team2.WebProject1.user.dto.UserDTO;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.mapper.UserMapper;
import Team2.WebProject1.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserDTO> getUserById(Integer id) {
        return userRepository.findById(id)
                .map(UserMapper::toDTO);
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.toEntity(userDTO);
        User savedUser = userRepository.save(user);
        return UserMapper.toDTO(savedUser);
    }
    //todo 유저업데이트시 이메일 중복에 의해 작동 안하는 이슈 발생
//    public UserDTO updateUser(UserDTO userDTO) {
//        User user = UserMapper.toEntity(userDTO);
//        User updatedUser = userRepository.save(user);
//        return UserMapper.toDTO(updatedUser);
//    }

    public void deleteUserById(Integer id) {
        userRepository.deleteById(id);
    }
    // 로그인 메서드 추가
    public Optional<UserDTO> login(String email, String password) {
        Optional<User> userOpt = userRepository.findByUsrEmailAndUsrPassword(email, password);
        return userOpt.map(user -> new UserDTO(user.getUsrId(), user.getUsrEmail(), user.getUsrPassword(), user.getUsrName(), user.getUsrPhone(), user.getUsrSports()));
    }
}