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
import Team2.WebProject1.posts.entity.Post;
import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.repository.PostRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    @Autowired
    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    public boolean isEmailDuplicate(String email) {
        return userRepository.findByUsrEmail(email).isPresent();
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
        if (isEmailDuplicate(userDTO.getUsrEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }
        User user = UserMapper.toEntity(userDTO);
        User savedUser = userRepository.save(user);
        return UserMapper.toDTO(savedUser);
    }
    //todo 유저업데이트시 이메일 중복에 의해 작동 안하는 이슈 발생
    public UserDTO updateUser(UserDTO userDTO) {
        // 유저 아이디로 기존 유저 조회
        Optional<User> existingUserOpt = userRepository.findById(userDTO.getUsrId());

        if (existingUserOpt.isPresent()) {
            User existingUser = existingUserOpt.get();

            // 아이디와 이메일을 제외한 다른 정보 업데이트
            if (userDTO.getUsrPassword() != null) {
                existingUser.setUsrPassword(userDTO.getUsrPassword());
            }
            if (userDTO.getUsrName() != null) {
                existingUser.setUsrName(userDTO.getUsrName());
            }
            if (userDTO.getUsrPhone() != null) {
                existingUser.setUsrPhone(userDTO.getUsrPhone());
            }
            if (userDTO.getUsrSports() != null) {
                existingUser.setUsrSports(userDTO.getUsrSports());
            }

            User updatedUser = userRepository.save(existingUser);
            return UserMapper.toDTO(updatedUser);
        } else {
            throw new IllegalArgumentException("User not found");
        }
    }

    public void deleteUserById(Integer id) {
        userRepository.deleteById(id);
    }
    // 로그인 메서드 추가
    public Optional<UserDTO> login(String email, String password) {
        Optional<User> userOpt = userRepository.findByUsrEmailAndUsrPassword(email, password);
        return userOpt.map(user -> new UserDTO(user.getUsrId(), user.getUsrEmail(), user.getUsrPassword(), user.getUsrName(), user.getUsrPhone(), user.getUsrSports()));
    }

    // 유저가 쓴 게시글 받아오는 메소드 추가
    public List<PostDTO> getUserPosts(int usrId) {
        List<Post> posts = postRepository.findByUser_UsrId(usrId);
        return posts.stream()
                .map(post -> PostDTO.builder()
                        .postId(post.getPostId())
                        .postName(post.getPostName())
                        .postContent(post.getPostContent())
                        .postDate(post.getPostDate())
                        .postUpdated(post.getPostUpdated())
//                        .postCreated(post.getPostCreated())
//                        .usrId(post.getUsrId())
                        .build())
                .collect(Collectors.toList());
    }

}