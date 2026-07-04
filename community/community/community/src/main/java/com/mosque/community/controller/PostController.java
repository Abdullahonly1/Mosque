package com.mosque.community.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mosque.community.entity.Post;
import com.mosque.community.entity.PostType;
import com.mosque.community.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    // ✅ Member + Host উভয়েই পোস্ট করতে পারবে
    @PostMapping("/mosque/{mosqueId}")
    public ResponseEntity<Post> createPostInMosque(
            @PathVariable Long mosqueId,
            @RequestParam("postType") String postType,           // ← String নেওয়া হয়েছে
            @RequestParam(value = "title", required = false) String title,
            @RequestParam("content") String content,
            @RequestParam(value = "items", required = false) String itemsJson,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam(value = "targetAmount", required = false) Double targetAmount,
            @RequestParam(value = "isMemberOnly", required = false, defaultValue = "false") boolean isMemberOnly,
            Authentication authentication) throws Exception {

        String username = authentication.getName();

        // String থেকে Enum এ কনভার্ট
        PostType type;
        try {
            type = PostType.valueOf(postType.toUpperCase());
        } catch (IllegalArgumentException e) {
            type = PostType.ANNOUNCEMENT; // Default
        }

        List<String> items = null;
        if (itemsJson != null && !itemsJson.trim().isEmpty()) {
            ObjectMapper mapper = new ObjectMapper();
            items = mapper.readValue(itemsJson, new TypeReference<List<String>>() {});
        }

        Post createdPost = postService.createPost(
                mosqueId,
                type,
                title,
                content,
                image,
                items,
                targetAmount,
                isMemberOnly,
                username
        );

        return ResponseEntity.ok(createdPost);
    }

    @GetMapping("/mosque/{mosqueId}")
    public ResponseEntity<List<Post>> getPostsByMosque(@PathVariable Long mosqueId) {
        return ResponseEntity.ok(postService.getPostsByMosque(mosqueId));
    }
}