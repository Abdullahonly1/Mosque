package com.mosque.community.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mosque.community.entity.*;
import com.mosque.community.repository.FollowRepository;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.repository.PostRepository;
import com.mosque.community.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final MosqueRepository mosqueRepository;
    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final NotificationService notificationService;

    @Value("${app.upload-dir}")
    private String uploadDir;

    public PostService(
            PostRepository postRepository,
            MosqueRepository mosqueRepository,
            UserRepository userRepository,
            FollowRepository followRepository,
            NotificationService notificationService) {
        this.postRepository = postRepository;
        this.mosqueRepository = mosqueRepository;
        this.userRepository = userRepository;
        this.followRepository = followRepository;
        this.notificationService = notificationService;
    }

    public Post createPost(
            Long mosqueId,
            PostType postType,
            String title,
            String content,
            MultipartFile image,
            List<String> items,
            Double targetAmount,
            boolean isMemberOnly,
            String username) {

        System.out.println("🔄 Creating post for MosqueId: " + mosqueId + " by User: " + username);
        System.out.println("🔥 POST REQUEST RECEIVED from Host/User: " + username + " for Mosque: " + mosqueId);

        // সঠিক মসজিদ লোড
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found with ID: " + mosqueId));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        // ✅ এখানে user ভেরিয়েবল ব্যবহার করা যাবে
        System.out.println("👤 User Role: " + user.getRole());
        System.out.println("🕌 Mosque ID: " + mosque.getId() + " | Name: " + mosque.getName());

        // Image upload
        String imageUrl = null;
        if (image != null && !image.isEmpty()) {
            try {
                String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                Files.createDirectories(filePath.getParent());
                Files.write(filePath, image.getBytes());
                imageUrl = "/uploads/images/" + fileName;
            } catch (IOException e) {
                throw new RuntimeException("Image upload failed", e);
            }
        }

        // Post তৈরি
        Post post = new Post();
        post.setMosque(mosque);
        post.setPostType(postType);
        post.setTitle(title);
        post.setContent(content);
        post.setImageUrl(imageUrl);
        post.setTargetAmount(targetAmount != null ? targetAmount : 0.0);
        post.setCollectedAmount(0.0);
        post.setMemberOnly(isMemberOnly);
        post.setUser(user);                    // ← Host/User কে পোস্ট করেছে

        if (items != null && !items.isEmpty()) {
            try {
                String itemsJson = new ObjectMapper().writeValueAsString(items);
                post.setItems(itemsJson);
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Items JSON conversion failed", e);
            }
        }

        Post savedPost = postRepository.save(post);

        System.out.println("✅ Post created successfully! Post ID: " + savedPost.getId() + " in Mosque: " + mosqueId);

        // Followers notification
        List<User> followers = followRepository.findByMosque(mosque).stream()
                .map(Follow::getUser)
                .collect(Collectors.toList());

        String message = switch (postType) {
            case ANNOUNCEMENT -> "নতুন অ্যানাউন্সমেন্ট: " + title;
            case PRAYER_TIME -> "নামাজের সময় আপডেট করা হয়েছে";
            case FASTING_TIME -> "রোজার সময় আপডেট করা হয়েছে";
            case ZAKAT -> "জাকাতের তালিকা আপডেট করা হয়েছে";
            case QURBANI -> "কোরবানির তালিকা আপডেট করা হয়েছে";
            default -> "নতুন পোস্ট: " + title;
        };

        notificationService.createNotificationsForFollowers(followers, mosque, message, savedPost.getId());

        return savedPost;
    }

    public List<Post> getPostsByMosque(Long mosqueId) {
        return postRepository.findByMosqueIdOrderByCreatedAtDesc(mosqueId);
    }

    public List<Post> getPostsByMosqueAndType(Long mosqueId, PostType postType) {
        return postRepository.findByMosqueIdAndPostTypeOrderByCreatedAtDesc(mosqueId, postType);
    }

    public List<Post> getFeedForUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<Mosque> followed = followRepository.findByUser(user).stream()
                .map(Follow::getMosque)
                .toList();
        if (followed.isEmpty()) return List.of();

        return postRepository.findByMosqueIdInOrderByCreatedAtDesc(
                followed.stream().map(Mosque::getId).toList()
        );
    }
}