package blog01.dto;

import java.time.Instant;

import blog01.entity.Role;
import blog01.entity.User;


public record UserResponse(
    long id,
    String username,
    Role role,
    String avatarUrl,
    Instant createdAt
){
    public static UserResponse from(User user){
        return new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getRole(),
            user.getAvatarUrl(),
            user.getCreatedAt()
        );
    }
}
