package blog01.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.NotificationDTO;
import blog01.security.UserInfo;
import blog01.service.NotificationService;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    @GetMapping
    public List<NotificationDTO> getOldNotifications(
        @RequestParam(required = false) Instant lastTime,
        @RequestParam(required = false) Long lastId,
        @AuthenticationPrincipal UserInfo user
    ){
        return notificationService.getOldNotifications(lastTime, lastId, user.getId());
    }

    @GetMapping("/new")
    public List<NotificationDTO> getNewNotifications(
        @RequestParam(required = false) Instant firstTime,
        @RequestParam(required = false) Long firstId,
        @AuthenticationPrincipal UserInfo user
    ){
        return notificationService.getNewNotifications(firstTime, firstId, user.getId());
    }

    @PostMapping("/{notifId}")
    public void toggleRead(
        @PathVariable Long notifId,
        @AuthenticationPrincipal UserInfo user
    ){
        notificationService.toggleRead(notifId, user.getId());
    }

    @GetMapping("/count")
    public long getUnreadCount(@AuthenticationPrincipal UserInfo user){
        return notificationService.getUnreadCount(user.getId());
    }
}
