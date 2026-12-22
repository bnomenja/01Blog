package blog01.dto;

import java.time.Instant;

public record OtherUserDTO(
    Long id,
    String username,
    String avatarUrl,
    Instant createdAt,
    boolean followed
){}

