package blog01.dto;

import java.time.Instant;

import blog01.entity.Comment;

public record CommentDTO(
    Long id,
    UserDTO owner,
    Instant createdAt,
    String content
){
    public static CommentDTO from(Comment com){
        return new CommentDTO(
            com.getId(),
            UserDTO.from(com.getOwner()),
            com.getCreatedAt(),
            com.getContent()
        );
    }
}

