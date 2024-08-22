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

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        try {
            UserDTO createdUser = userService.createUser(userDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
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
    // 로그인 엔드포인트 추가
    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestParam String email, @RequestParam String password) {
        Optional<UserDTO> userOpt = userService.login(email, password);
        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }
//    // 로그인 엔드포인트 (세션 사용)
//    @PostMapping("/login")
//    public ResponseEntity<UserDTO> login(@RequestParam String email, @RequestParam String password, HttpSession session) {
//        Optional<UserDTO> userOpt = userService.login(email, password);
//        if (userOpt.isPresent()) {
//            session.setAttribute("user", userOpt.get());
//            return ResponseEntity.ok(userOpt.get());
//        } else {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
//        }
//    }
//
//    // 로그아웃 엔드포인트
//    @PostMapping("/logout")
//    public ResponseEntity<Void> logout(HttpSession session) {
//        session.invalidate();
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }
}
