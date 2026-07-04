package com.mosque.community.service;
import com.mosque.community.dto.ChatSummary;
import com.mosque.community.entity.Message;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.MessageRepository;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final MosqueRepository mosqueRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository,
                          MosqueRepository mosqueRepository,
                          UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.mosqueRepository = mosqueRepository;
        this.userRepository = userRepository;
    }

    // ==================== PRIVATE CHAT ====================
    @Transactional
    public Message sendPrivateMessage(User sender, Long receiverId, String content) {
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Message message = Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(content)
                .sentAt(LocalDateTime.now())
                .isRead(false)
                .messageType(Message.MessageType.PRIVATE)
                .build();

        Message saved = messageRepository.save(message);
        System.out.println("✅ Private message saved from " + sender.getUsername() + " to " + receiver.getUsername());
        return saved;
    }

    public List<Message> getPrivateMessages(User sender, Long receiverId) {
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        return messageRepository.findBySenderAndReceiverOrReceiverAndSenderOrderBySentAtAsc(
                sender, receiver, receiver, sender);
    }

    // ==================== MOSQUE GROUP CHAT ====================
    @Transactional
    public Message sendMosqueMessage(User sender, Mosque mosque, String content) {
        Message message = Message.builder()
                .sender(sender)
                .mosque(mosque)
                .content(content)
                .sentAt(LocalDateTime.now())
                .isRead(false)
                .messageType(Message.MessageType.MOSQUE_CHAT)
                .build();
        return messageRepository.save(message);
    }

    public List<Message> getMosqueChat(Long mosqueId) {
        return messageRepository.findByMosqueIdOrderBySentAtAsc(mosqueId);
    }

    // ==================== USER TO HOST CHAT ====================
    @Transactional
    public Message sendMessageToHost(User sender, Long mosqueId, String content) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        Message message = Message.builder()
                .sender(sender)
                .receiver(mosque.getHost())
                .mosque(mosque)
                .content(content)
                .sentAt(LocalDateTime.now())
                .isRead(false)
                .messageType(Message.MessageType.HOST_USER_CHAT)
                .build();

        Message saved = messageRepository.save(message);
        System.out.println("✅ Host message saved from " + sender.getUsername() + " to mosque " + mosque.getName());
        return saved;
    }
    @Transactional
    public Message sendHostReply(
            User host,
            Long mosqueId,
            Long userId,
            String content
    ) {

        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Message message = Message.builder()
                .sender(host)
                .receiver(user)
                .mosque(mosque)
                .content(content)
                .sentAt(LocalDateTime.now())
                .isRead(false)
                .messageType(Message.MessageType.HOST_USER_CHAT)
                .build();

        return messageRepository.save(message);
    }

    // ==================== UTILITY ====================
    public long getUnreadCount(User user) {
        return messageRepository.countByReceiverAndIsReadFalse(user);
    }

    @Transactional
    public void markAsRead(Long messageId) {
        Message message = messageRepository.findById(messageId).orElse(null);
        if (message != null) {
            message.setRead(true);
            messageRepository.save(message);
        }
    }

    // ==================== CHAT SUMMARIES ====================
    // getUserChatSummary এর ভিতরে private চ্যাট যোগ করো
    public List<ChatSummary> getUserChatSummary(User user) {
        if (user == null) return List.of();

        List<ChatSummary> mosqueChats = messageRepository.findDistinctMosquesBySender(user.getId());
        List<ChatSummary> privateChats = messageRepository.findDistinctPrivateChats(user.getId());

        List<ChatSummary> all = new ArrayList<>();
        all.addAll(mosqueChats);
        all.addAll(privateChats);

        System.out.println("📊 TOTAL CHATS FOUND: " + all.size() + " for " + user.getUsername());
        return all;
    }

    public List<ChatSummary> getHostInbox(User host) {
        if (host == null) {
            System.out.println("❌ Host null in getHostInbox");
            return List.of();
        }
        List<ChatSummary> chats = messageRepository.findDistinctSendersByReceiver(host.getId());
        System.out.println("📊 HOST INBOX FOUND: " + chats.size() + " for " + host.getUsername());
        chats.forEach(c -> System.out.println("   → " + c.getUsername() + " | " + c.getLastMessage()));
        return chats;
    }

    // ==================== USER ↔ HOST CHAT ====================
    public List<Message> getUserHostChat(Mosque mosque, User user) {
        if (mosque == null || user == null) {
            System.out.println("❌ Mosque or User is null in getUserHostChat");
            return List.of();
        }
        //return messageRepository.findUserHostChat(mosque, user);
        //adds
        User host = mosque.getHost();

        return messageRepository.findUserHostChat(
                mosque,
                user,
                host
        );
    }
}