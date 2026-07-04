package com.mosque.community.service;

import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.Notification;
import com.mosque.community.entity.User;
import com.mosque.community.repository.NotificationRepository;
import com.mosque.community.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;


    public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    public void createNotificationsForFollowers(List<User> followers, Mosque mosque, String message, Long postId) {
        for (User user : followers) {
            // builder() ছাড়া সাধারণ new + setter
            Notification notification = new Notification();
            notification.setUser(user);
            notification.setMosque(mosque);
            notification.setMessage(message);
            // isRead ডিফল্ট false আছে
            // notification.setRead(false); // optional
            // createdAt ডিফল্ট আছে
            // notification.setCreatedAt(LocalDateTime.now()); // optional

            notificationRepository.save(notification);
        }
    }

    public List<Notification> getNotifications(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return notificationRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public List<Notification> getUnreadNotifications(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return notificationRepository.findByUserAndIsReadFalseOrderByCreatedAtDesc(user);
    }

    public long getUnreadCount(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return notificationRepository.countByUserAndIsReadFalse(user);
    }

    public void markAsRead(Long id, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        if (!notification.getUser().equals(user)) {
            throw new RuntimeException("Not your notification");
        }

        notification.setRead(true);
        notificationRepository.save(notification);
    }
}
