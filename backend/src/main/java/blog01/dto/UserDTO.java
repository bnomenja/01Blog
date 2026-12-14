package blog01.dto;

import java.time.Instant;

import blog01.entity.Role;
import blog01.entity.User;


public record UserDTO(
    Long id,
    String username,
    Role role,
    String avatarUrl,
    Instant createdAt
){
    public static UserDTO from(User user){
        return new UserDTO(
            user.getId(),
            user.getUsername(),
            user.getRole(),
            user.getAvatarUrl(),
            user.getCreatedAt()
        );
    }
}
