package com.mosque.community.controller;

import com.mosque.community.entity.Mosque;
import com.mosque.community.service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/follow")
@CrossOrigin(origins = "http://localhost:5173")
public class FollowController {

    private final FollowService followService;

    public FollowController(FollowService followService) {
        this.followService = followService;
    }

    @PostMapping("/{mosqueId}")
    public ResponseEntity<String> followMosque(@PathVariable Long mosqueId, Authentication authentication) {
        try {
            followService.follow(mosqueId, authentication.getName());
            return ResponseEntity.ok("✅ Mosque followed successfully");
        } catch (RuntimeException e) {
            if (e.getMessage().contains("already following")) {
                return ResponseEntity.badRequest().body("⚠️ You are already following this mosque");
            }
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }

    @DeleteMapping("/{mosqueId}")
    public ResponseEntity<String> unfollowMosque(@PathVariable Long mosqueId, Authentication authentication) {
        try {
            followService.unfollow(mosqueId, authentication.getName());
            return ResponseEntity.ok("✅ Mosque unfollowed successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/my")
    public ResponseEntity<List<Mosque>> getMyFollowedMosques(Authentication authentication) {
        return ResponseEntity.ok(followService.getFollowedMosques(authentication.getName()));
    }

    @GetMapping("/check/{mosqueId}")
    public ResponseEntity<Boolean> isFollowing(@PathVariable Long mosqueId, Authentication authentication) {
        return ResponseEntity.ok(followService.isFollowing(mosqueId, authentication.getName()));
    }
}