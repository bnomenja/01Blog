package blog01.service;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import blog01.dto.NotificationDTO;
import blog01.entity.Notification;
import blog01.repository.NotificationRepository;
import jakarta.transaction.Transactional;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    public NotificationService(
        NotificationRepository notificationRepository
    ){
        this.notificationRepository = notificationRepository;
    }

    public void toggleRead(Long notificationId,Long userId){
        Notification notif = notificationRepository.findById(notificationId).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        if (!notif.getReceiver().getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        notif.setRead(!notif.isRead());
        notificationRepository.save(notif);
    }

    @Transactional
    public List<NotificationDTO>getOldNotifications(Instant lastTime, Long lastId, Long userId){
        Pageable limit = PageRequest.of(0, 10);

        List<Notification> notifs = (lastTime == null || lastId == null) ? 
        notificationRepository.findByReceiverIdOrderByCreatedAtDescIdDesc(userId, limit):
        notificationRepository.findAfter(userId, lastTime, lastId, limit);

        return notifs.stream().map(NotificationDTO::from).toList();
    }

    @Transactional
    public List<NotificationDTO>getNewNotifications(Instant firstTime, Long firstId, Long userId){
        Pageable limit = PageRequest.of(0, 10);

        List<Notification> notifs = notificationRepository.findNewer(userId, firstTime, firstId, limit);

        return notifs.stream().map(NotificationDTO::from).toList();
    }

    public long getUnreadCount(Long userId){
        return notificationRepository.countByReceiverIdAndReadFalse(userId);
    }

}
