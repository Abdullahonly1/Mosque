//package com.mosque.community.controller;
//
//import com.mosque.community.dto.ChatSummary;
//import com.mosque.community.entity.Message;
//import com.mosque.community.entity.Mosque;
//import com.mosque.community.entity.User;
//import com.mosque.community.repository.UserRepository;
//import com.mosque.community.service.MessageService;
//import com.mosque.community.service.MosqueService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/messages")
//@CrossOrigin(origins = "http://localhost:5173")
//public class MessageController {
//
//    private final MessageService messageService;
//    private final MosqueService mosqueService;
//    private final UserRepository userRepository;
//
//    public MessageController(MessageService messageService, MosqueService mosqueService, UserRepository userRepository) {
//        this.messageService = messageService;
//        this.mosqueService = mosqueService;
//        this.userRepository = userRepository;
//    }
//
//    private User getCurrentUser() {
//        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//
//        if (principal instanceof User user) {
//            System.out.println("✅ getCurrentUser() -> Found User entity: " + user.getUsername());
//            return user;
//        }
//
//        if (principal instanceof org.springframework.security.core.userdetails.UserDetails details) {
//            String username = details.getUsername();
//            User user = userRepository.findByUsername(username).orElse(null);
//            System.out.println("✅ getCurrentUser() -> Found via UserDetails: " + (user != null ? user.getUsername() : "NULL"));
//            return user;
//        }
//
//        System.out.println("❌ getCurrentUser() -> Unknown principal type: " + principal.getClass().getName());
//        return null;
//    }
//
//    // ==================== HOST CHAT ====================
//    @PostMapping("/host/{mosqueId}")
//    public ResponseEntity<Message> sendMessageToHost(
//            @PathVariable Long mosqueId,
//            @RequestBody String content) {
//
//        User sender = getCurrentUser();
//        if (sender == null) {
//            System.out.println("❌ Sender is NULL - 401");
//            return ResponseEntity.status(401).build();
//        }
//
//        Mosque mosque = mosqueService.getMosqueById(mosqueId);
//        if (mosque == null || mosque.getHost() == null) {
//            return ResponseEntity.badRequest().build();
//        }
//
//        Message message = messageService.sendMessageToHost(sender, mosqueId, content);
//        System.out.println("✅ Message saved from " + sender.getUsername());
//        return ResponseEntity.ok(message);
//    }
//
//    @GetMapping("/host/{mosqueId}")
//    public ResponseEntity<List<Message>> getHostChat(@PathVariable Long mosqueId) {
//        User user = getCurrentUser();
//        if (user == null) {
//            System.out.println("❌ User NULL in getHostChat - 401");
//            return ResponseEntity.status(401).build();
//        }
//
//        Mosque mosque = mosqueService.getMosqueById(mosqueId);
//        if (mosque == null) return ResponseEntity.badRequest().build();
//
//        List<Message> messages = messageService.getUserHostChat(mosque, user);
//        System.out.println("✅ Loaded " + messages.size() + " messages for chat");
//        return ResponseEntity.ok(messages);
//    }
//
//    // ==================== CHAT LISTS ====================
//    @GetMapping("/my-chats")
//    public ResponseEntity<List<ChatSummary>> getMyChats() {
//        User user = getCurrentUser();
//        if (user == null) return ResponseEntity.status(401).build();
//        return ResponseEntity.ok(messageService.getUserChatSummary(user));
//    }
//
//    @GetMapping("/host/inbox")
//    public ResponseEntity<List<ChatSummary>> getHostInbox() {
//        User host = getCurrentUser();
//        if (host == null) return ResponseEntity.status(401).build();
//        return ResponseEntity.ok(messageService.getHostInbox(host));
//    }
//
//    // ==================== PRIVATE CHAT (User ↔ User) ====================
//    @PostMapping("/private/{receiverId}")
//    public ResponseEntity<Message> sendPrivateMessage(
//            @PathVariable Long receiverId,
//            @RequestBody String content) {
//
//        User sender = getCurrentUser();
//        if (sender == null) {
//            System.out.println("❌ Sender NULL in private chat - 401");
//            return ResponseEntity.status(401).build();
//        }
//
//        try {
//            Message message = messageService.sendPrivateMessage(sender, receiverId, content);
//            return ResponseEntity.ok(message);
//        } catch (Exception e) {
//            System.err.println("❌ Private message send error: " + e.getMessage());
//            return ResponseEntity.badRequest().build();
//        }
//    }
//
//    @GetMapping("/private/{receiverId}")
//    public ResponseEntity<List<Message>> getPrivateChat(
//            @PathVariable Long receiverId) {
//
//        User sender = getCurrentUser();
//        if (sender == null) {
//            System.out.println("❌ Sender NULL in getPrivateChat - 401");
//            return ResponseEntity.status(401).build();
//        }
//
//        try {
//            List<Message> messages = messageService.getPrivateMessages(sender, receiverId);
//            return ResponseEntity.ok(messages);
//        } catch (Exception e) {
//            System.err.println("❌ Private chat load error: " + e.getMessage());
//            return ResponseEntity.badRequest().build();
//        }
//    }
//}



package com.mosque.community.controller;

import com.mosque.community.dto.ChatSummary;
import com.mosque.community.entity.Message;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.UserRepository;
import com.mosque.community.service.MessageService;
import com.mosque.community.service.MosqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "http://localhost:5173")
public class MessageController {

    private final MessageService messageService;
    private final MosqueService mosqueService;
    private final UserRepository userRepository;

    public MessageController(
            MessageService messageService,
            MosqueService mosqueService,
            UserRepository userRepository
    ) {
        this.messageService = messageService;
        this.mosqueService = mosqueService;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {

        Object principal = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        if (principal instanceof User user) {
            System.out.println("✅ Current User: " + user.getUsername());
            return user;
        }

        if (principal instanceof org.springframework.security.core.userdetails.UserDetails details) {

            String username = details.getUsername();

            User user = userRepository
                    .findByUsername(username)
                    .orElse(null);

            System.out.println("✅ Current User from UserDetails: "
                    + (user != null ? user.getUsername() : "NULL"));

            return user;
        }

        System.out.println("❌ Unknown principal type");

        return null;
    }

    // =========================================================
    // USER -> HOST MESSAGE
    // =========================================================

    @PostMapping("/host/{mosqueId}")
    public ResponseEntity<Message> sendMessageToHost(
            @PathVariable Long mosqueId,
            @RequestBody String content
    ) {

        User sender = getCurrentUser();

        if (sender == null) {
            return ResponseEntity.status(401).build();
        }

        Mosque mosque = mosqueService.getMosqueById(mosqueId);

        if (mosque == null || mosque.getHost() == null) {
            return ResponseEntity.badRequest().build();
        }

        try {

            Message message = messageService.sendMessageToHost(
                    sender,
                    mosqueId,
                    content
            );

            System.out.println("✅ User -> Host message saved");

            return ResponseEntity.ok(message);

        } catch (Exception e) {

            System.out.println("❌ sendMessageToHost error: " + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }

    // =========================================================
    // HOST -> USER REPLY
    // =========================================================

    @PostMapping("/host/{mosqueId}/{userId}")
    public ResponseEntity<Message> sendHostReply(
            @PathVariable Long mosqueId,
            @PathVariable Long userId,
            @RequestBody String content
    ) {

        User host = getCurrentUser();

        if (host == null) {
            return ResponseEntity.status(401).build();
        }

        try {

            Message message = messageService.sendHostReply(
                    host,
                    mosqueId,
                    userId,
                    content
            );

            System.out.println("✅ Host -> User reply saved");

            return ResponseEntity.ok(message);

        } catch (Exception e) {

            System.out.println("❌ Host reply failed: " + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }

    // =========================================================
    // LOAD HOST ↔ USER CHAT
    // =========================================================

    @GetMapping("/host/{mosqueId}/{userId}")
    public ResponseEntity<List<Message>> getHostChat(
            @PathVariable Long mosqueId,
            @PathVariable Long userId
    ) {

        User currentUser = getCurrentUser();

        if (currentUser == null) {
            System.out.println("❌ Current user NULL");
            return ResponseEntity.status(401).build();
        }

        Mosque mosque = mosqueService.getMosqueById(mosqueId);

        if (mosque == null) {
            System.out.println("❌ Mosque NULL");
            return ResponseEntity.badRequest().build();
        }

        User targetUser = userRepository
                .findById(userId)
                .orElse(null);

        if (targetUser == null) {
            System.out.println("❌ Target user NULL");
            return ResponseEntity.badRequest().build();
        }

        try {

            List<Message> messages;

            // HOST VIEWING CHAT
            if (currentUser.getId().equals(mosque.getHost().getId())) {

                messages = messageService.getUserHostChat(
                        mosque,
                        targetUser
                );

                System.out.println("✅ Host loaded user chat");

            } else {

                // USER VIEWING CHAT
                messages = messageService.getUserHostChat(
                        mosque,
                        currentUser
                );

                System.out.println("✅ User loaded host chat");
            }

            System.out.println("✅ Loaded " + messages.size() + " messages");

            return ResponseEntity.ok(messages);

        } catch (Exception e) {

            System.out.println("❌ Chat load failed: " + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }

    // =========================================================
    // MY CHAT LIST
    // =========================================================

    @GetMapping("/my-chats")
    public ResponseEntity<List<ChatSummary>> getMyChats() {

        User user = getCurrentUser();

        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(
                messageService.getUserChatSummary(user)
        );
    }

    // =========================================================
    // HOST INBOX
    // =========================================================

    @GetMapping("/host/inbox")
    public ResponseEntity<List<ChatSummary>> getHostInbox() {

        User host = getCurrentUser();

        if (host == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(
                messageService.getHostInbox(host)
        );
    }

    // =========================================================
    // PRIVATE CHAT
    // =========================================================

    @PostMapping("/private/{receiverId}")
    public ResponseEntity<Message> sendPrivateMessage(
            @PathVariable Long receiverId,
            @RequestBody String content
    ) {

        User sender = getCurrentUser();

        if (sender == null) {
            return ResponseEntity.status(401).build();
        }

        try {

            Message message = messageService.sendPrivateMessage(
                    sender,
                    receiverId,
                    content
            );

            return ResponseEntity.ok(message);

        } catch (Exception e) {

            System.out.println("❌ Private message send error: "
                    + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/private/{receiverId}")
    public ResponseEntity<List<Message>> getPrivateChat(
            @PathVariable Long receiverId
    ) {

        User sender = getCurrentUser();

        if (sender == null) {
            return ResponseEntity.status(401).build();
        }

        try {

            List<Message> messages =
                    messageService.getPrivateMessages(
                            sender,
                            receiverId
                    );

            return ResponseEntity.ok(messages);

        } catch (Exception e) {

            System.out.println("❌ Private chat load error: "
                    + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }
}