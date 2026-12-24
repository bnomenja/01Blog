package blog01.dto;

import java.time.Instant;

import blog01.entity.MediaKind;

public record PostDTO(
    Long id,
    UserDTO owner,
    String description,
    String mediaUrl,
    MediaKind mediaKind,
    Instant createdAt,
    boolean liked,
    Long reactionsCount,
    Long commentsCount
) {}