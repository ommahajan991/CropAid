package agri.cropaid.user.service.implementation;

import org.springframework.stereotype.Service;

import agri.cropaid.user.dto.LoginRequest;
import agri.cropaid.user.dto.RegisterRequest;
import agri.cropaid.user.dto.UserResponse;
import agri.cropaid.user.entity.User;
import agri.cropaid.user.mapper.UserMapper;
import agri.cropaid.user.repository.UserRepository;
import agri.cropaid.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponse register(RegisterRequest request) {

        User user = userMapper.toEntity(request);
        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return userMapper.toResponse(user);
    }
}
