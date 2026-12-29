package blog01.dto;

import java.time.Instant;

import blog01.entity.Notification;

public record NotificationDTO(
    Long id,
    Long postID,
    UserDTO origin,
    Boolean isread,
    Instant createdAt
){
    public static NotificationDTO from(Notification notif){
        return new NotificationDTO(
            notif.getId(),
            notif.getPost().getId(),
            UserDTO.from(notif.getPost().getOwner()), 
            notif.isRead(),
            notif.getCreatedAt()
        );
    }
}