package Team2.WebProject1.user.controller;

import Team2.WebProject1.user.dto.UserDTO;
import Team2.WebProject1.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import Team2.WebProject1.posts.dto.PostDTO;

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

    // 회원가입 처리
    @PostMapping("/register")
    public String createUser(@ModelAttribute("user") UserDTO userDTO, Model model) {
        try {
            UserDTO createdUser = userService.createUser(userDTO);
            model.addAttribute("user", createdUser);
            return "redirect:/users/login";  // 회원가입 후 로그인 페이지로 리디렉션
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "이미 사용 중인 이메일입니다. 다른 이메일을 사용해주세요.");
            return "user/register-form";  // 오류 시 다시 회원가입 폼으로 리디렉션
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
            List<PostDTO> userPosts = userService.getUserPosts(loggedInUser.getUsrId());
            model.addAttribute("userPosts", userPosts);

            return "user/user-profile";  // 프로필 페이지
        } else {
            return "redirect:/users/login";  // 로그인되지 않은 경우 로그인 페이지로 리디렉션
        }
    }

    @GetMapping("/edit")
    public String editUserForm(HttpSession session, Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            model.addAttribute("user", loggedInUser);
            return "user/user-edit";
        } else {
            return "redirect:/users/login"; // 로그인되지 않은 경우 로그인 페이지로 리디렉션
        }
    }

    @PostMapping("/edit")
    public String updateUser(@ModelAttribute("user") UserDTO userDTO, HttpSession session, Model model) {
        try {
            UserDTO updatedUser = userService.updateUser(userDTO);
            session.setAttribute("loggedInUser", updatedUser); // 업데이트된 유저 정보 세션에 저장
            return "redirect:/users/profile"; // 프로필 페이지로 리디렉션
        } catch (Exception e) {
            model.addAttribute("error", "회원 정보 수정 중 오류가 발생했습니다.");
            return "user/user-edit"; // 수정된 부분: 오류 발생 시에도 user-edit으로 리디렉션
        }
    }
}