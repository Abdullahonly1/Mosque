package com.mosque.community.repository;

import com.mosque.community.dto.ChatSummary;
import com.mosque.community.entity.Message;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    // Private Chat - দুই দিক থেকে মেসেজ লোড
    List<Message> findBySenderAndReceiverOrReceiverAndSenderOrderBySentAtAsc(
            User sender1, User receiver1, User sender2, User receiver2);
    //adds
    @Query("""
SELECT m FROM Message m
WHERE m.mosque = :mosque
AND (
    (m.sender = :user AND m.receiver = :host)
    OR
    (m.sender = :host AND m.receiver = :user)
)
ORDER BY m.sentAt ASC
""")
    List<Message> findUserHostChat(
            @Param("mosque") Mosque mosque,
            @Param("user") User user,
            @Param("host") User host
    );

    List<Message> findByMosqueIdOrderBySentAtAsc(Long mosqueId);

    @Query("SELECT m FROM Message m WHERE m.mosque = :mosque " +
            "AND (m.sender = :user OR m.receiver = :user) " +
            "ORDER BY m.sentAt ASC")
    List<Message> findUserHostChat(@Param("mosque") Mosque mosque, @Param("user") User user);

    long countByReceiverAndIsReadFalse(User receiver);

    // Mosque/Host চ্যাট সামারি
    @Query("SELECT DISTINCT NEW com.mosque.community.dto.ChatSummary(" +
            "m.mosque.id, m.mosque.host.username, m.mosque.name, 'HOST', " +
            "(SELECT m2.content FROM Message m2 WHERE m2.mosque.id = m.mosque.id " +
            "ORDER BY m2.sentAt DESC LIMIT 1), m.mosque.id) " +
            "FROM Message m " +
            "WHERE (m.sender.id = :userId OR m.receiver.id = :userId) " +
            "AND m.mosque IS NOT NULL " +
            "GROUP BY m.mosque.id, m.mosque.host.username, m.mosque.name")
    List<ChatSummary> findDistinctMosquesBySender(@Param("userId") Long userId);

    // Host Inbox
    @Query("SELECT DISTINCT NEW com.mosque.community.dto.ChatSummary(" +
            "m.sender.id, m.sender.username, m.sender.username, 'HOST', " +
            "(SELECT m2.content FROM Message m2 WHERE m2.sender.id = m.sender.id " +
            "AND m2.receiver.id = :hostId ORDER BY m2.sentAt DESC LIMIT 1), m.mosque.id) " +
            "FROM Message m " +
            "WHERE m.receiver.id = :hostId " +
            "AND m.sender.id != :hostId " +
            "AND m.mosque IS NOT NULL " +
            "GROUP BY m.sender.id, m.sender.username, m.mosque.id")
    List<ChatSummary> findDistinctSendersByReceiver(@Param("hostId") Long hostId);

    // ==================== PRIVATE CHAT সামারি (সহজ ভার্সন) ====================
    @Query("SELECT DISTINCT NEW com.mosque.community.dto.ChatSummary(" +
            "CASE WHEN m.sender.id = :userId THEN m.receiver.id ELSE m.sender.id END, " +
            "CASE WHEN m.sender.id = :userId THEN m.receiver.username ELSE m.sender.username END, " +
            "CASE WHEN m.sender.id = :userId THEN m.receiver.username ELSE m.sender.username END, " +
            "'PRIVATE', " +
            "m.content, null) " +
            "FROM Message m " +
            "WHERE m.messageType = 'PRIVATE' " +
            "AND (m.sender.id = :userId OR m.receiver.id = :userId) " +
            "AND m.sentAt = (SELECT MAX(m2.sentAt) FROM Message m2 " +
            "WHERE m2.messageType = 'PRIVATE' AND ((m2.sender.id = m.sender.id AND m2.receiver.id = m.receiver.id) " +
            "OR (m2.sender.id = m.receiver.id AND m2.receiver.id = m.sender.id)))")
    List<ChatSummary> findDistinctPrivateChats(@Param("userId") Long userId);
}