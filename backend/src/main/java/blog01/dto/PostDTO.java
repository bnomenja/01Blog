package blog01.dto;

import java.time.Instant;

import blog01.entity.MediaKind;
import blog01.entity.Post;

public record PostDTO (
    Long id,
    UserDTO owner,
    String description,
    String mediaUrl,
    MediaKind mediaKind,
    Instant createdAt
){
    public static  PostDTO from(Post post){
        return new PostDTO(
            post.getId(),
            UserDTO.from(post.getOwner()),
            post.getDescription(),
            post.getMediaUrl(),
            post.getMediaKind(),
            post.getCreatedAt()
        );
    }
}