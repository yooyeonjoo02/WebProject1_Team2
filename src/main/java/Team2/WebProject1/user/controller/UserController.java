package Team2.WebProject1.user.controller;

import Team2.WebProject1.user.dto.UserDTO;
import Team2.WebProject1.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 회원가입 폼 페이지로 이동하는 메서드
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new UserDTO());
        return "user/register-form";  // 회원가입 폼 페이지
    }

    // 회원가입 처리 메서드 (사용자 생성)
    @PostMapping
    public String createUser(@ModelAttribute("user") UserDTO userDTO, Model model) {
        try {
            UserDTO createdUser = userService.createUser(userDTO);
            model.addAttribute("successMessage", "User created successfully!");
            return "redirect:/users/login";  // 성공적으로 생성되면 로그인 페이지로 리디렉션
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", "Error creating user: " + e.getMessage());
            return "user/register-form";  // 에러가 발생하면 다시 회원가입 폼으로 돌아감
        }
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Integer id) {
        Optional<UserDTO> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Integer id, @RequestBody UserDTO updatedUserDTO) {
        Optional<UserDTO> existingUser = userService.getUserById(id);
        if (existingUser.isPresent()) {
            updatedUserDTO.setUsrId(id);
            UserDTO updatedUser = userService.updateUser(updatedUserDTO);
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        if (userService.getUserById(id).isPresent()) {
            userService.deleteUserById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    // 로그인 폼 페이지
    @GetMapping("/login")
    public String loginForm() {
        return "user/login-form";  // 로그인 폼 페이지
    }



    // 로그인 처리
    @PostMapping("/login")
    public String login(@RequestParam("email") String email, @RequestParam("password") String password, HttpSession session) {
        Optional<UserDTO> userOpt = userService.login(email, password);
        if (userOpt.isPresent()) {
            session.setAttribute("loggedInUser", userOpt.get());
            return "redirect:/users/profile";  // 프로필 페이지로 리디렉션
        } else {
            return "redirect:/users/login?error";  // 로그인 실패 시 다시 로그인 페이지로 리디렉션
        }
    }

    // 로그아웃 처리
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();  // 세션 무효화
        return "redirect:/users/login";  // 로그아웃 후 로그인 페이지로 리디렉션
    }

    // 유저 프로필 페이지 (로그인된 사용자만 접근 가능)
    @GetMapping("/profile")
    public String userProfile(HttpSession session, Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser != null) {
            // 유저 정보 추가
            model.addAttribute("user", loggedInUser);

            // 유저가 쓴 게시글 리스트 추가
//            List<PostDTO> userPosts = userService.getUserPosts(loggedInUser.getUsrId());
//            model.addAttribute("userPosts", userPosts);

            return "user/user-profile";  // 프로필 페이지
        } else {
            return "redirect:/users/login";  // 로그인되지 않은 경우 로그인 페이지로 리디렉션
        }
    }
}