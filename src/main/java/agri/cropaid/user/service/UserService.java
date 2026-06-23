package agri.cropaid.user.service;

import agri.cropaid.user.dto.LoginRequest;
import agri.cropaid.user.dto.RegisterRequest;
import agri.cropaid.user.dto.UserResponse;

public interface UserService {

    UserResponse register(RegisterRequest request);

    UserResponse login(LoginRequest request);
}
