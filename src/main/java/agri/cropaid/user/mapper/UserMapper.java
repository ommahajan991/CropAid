package agri.cropaid.user.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import agri.cropaid.user.dto.RegisterRequest;
import agri.cropaid.user.dto.UserResponse;
import agri.cropaid.user.entity.User;

@Component
public class UserMapper {

    private final ModelMapper mapper;

    public UserMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public User toEntity(RegisterRequest request) {
        return mapper.map(request, User.class);
    }

    public UserResponse toResponse(User user) {
        return mapper.map(user, UserResponse.class);
    }
}
