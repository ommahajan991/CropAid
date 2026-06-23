package agri.cropaid.user.controller;

import org.springframework.web.bind.annotation.*;

import agri.cropaid.user.dto.LoginRequest;
import agri.cropaid.user.dto.RegisterRequest;
import agri.cropaid.user.dto.UserResponse;
import agri.cropaid.user.service.UserService;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}
