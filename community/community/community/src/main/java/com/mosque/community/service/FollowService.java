package com.mosque.community.service;

import com.mosque.community.entity.Follow;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.FollowRepository;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FollowService {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;
    private final MosqueRepository mosqueRepository;

    @Transactional
    public Follow follow(Long mosqueId, String username) {
        System.out.println("🔄 Follow attempt - User: " + username + ", MosqueId: " + mosqueId);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        // Check if already following
        if (followRepository.existsByUserAndMosque(user, mosque)) {
            System.out.println("⚠️ Already following this mosque");
            throw new RuntimeException("You are already following this mosque");
        }

        Follow follow = new Follow();
        follow.setUser(user);
        follow.setMosque(mosque);
        follow.setFollowedAt(LocalDateTime.now());

        Follow saved = followRepository.save(follow);
        System.out.println("✅ FOLLOW SAVED SUCCESSFULLY!");

        return saved;
    }

    @Transactional
    public void unfollow(Long mosqueId, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        followRepository.deleteByUserAndMosque(user, mosque);
        System.out.println("✅ Unfollowed successfully");
    }

    public List<Mosque> getFollowedMosques(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return followRepository.findMosquesByUser(user);
    }

    public boolean isFollowing(Long mosqueId, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return followRepository.existsByUserAndMosque(user,
                mosqueRepository.findById(mosqueId).orElse(null));
    }
}