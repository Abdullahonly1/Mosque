package com.mosque.community.controller;

import com.mosque.community.entity.MembershipRequest;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.UserRepository;
import com.mosque.community.service.MembershipRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membership-requests")
@CrossOrigin(origins = "*")
public class MembershipRequestController {

    private final MembershipRequestService membershipRequestService;
    private final UserRepository userRepository;

    public MembershipRequestController(MembershipRequestService membershipRequestService,
                                       UserRepository userRepository) {
        this.membershipRequestService = membershipRequestService;
        this.userRepository = userRepository;
    }

    @PostMapping("/send/{mosqueId}")
    public ResponseEntity<MembershipRequest> sendRequest(
            @PathVariable Long mosqueId,
            @RequestBody(required = false) String message) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = null;

        if (authentication != null) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof User) {
                user = (User) principal;
            } else if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                user = userRepository.findByUsername(username).orElse(null);
            }
        }

        if (user == null) {
            System.out.println("❌ CRITICAL: No authenticated User found!");
            return ResponseEntity.status(401).build();
        }

        System.out.println("✅ User authenticated successfully: " + user.getUsername());

        MembershipRequest request = membershipRequestService.sendRequest(user, mosqueId, message);
        return ResponseEntity.ok(request);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<MembershipRequest>> getPendingRequests() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User host = null;

        if (authentication != null) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof User) {
                host = (User) principal;
            } else if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                host = userRepository.findByUsername(username).orElse(null);
            }
        }

        if (host == null || host.getOwnedMosques() == null || host.getOwnedMosques().isEmpty()) {
            System.out.println("No owned mosque found for host");
            return ResponseEntity.ok(List.of());
        }

        Mosque mosque = host.getOwnedMosques().get(0);
        List<MembershipRequest> requests = membershipRequestService.getPendingRequests(mosque);

        System.out.println("Pending requests found: " + requests.size());

        return ResponseEntity.ok(requests);
    }

    @PutMapping("/{requestId}/approve")
    public ResponseEntity<MembershipRequest> approveRequest(
            @PathVariable Long requestId,
            @RequestBody(required = false) String responseMessage) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User host = null;

        if (authentication != null) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof User) {
                host = (User) principal;
            } else if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                host = userRepository.findByUsername(username).orElse(null);
            }
        }

        if (host == null) {
            System.out.println("❌ Host not found for approve!");
            return ResponseEntity.status(401).build();
        }

        System.out.println("✅ Host approving: " + host.getUsername());

        MembershipRequest request = membershipRequestService.approveRequest(requestId, host, responseMessage);
        return ResponseEntity.ok(request);
    }

    @PutMapping("/{requestId}/reject")
    public ResponseEntity<MembershipRequest> rejectRequest(
            @PathVariable Long requestId,
            @RequestBody(required = false) String responseMessage) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User host = null;

        if (authentication != null) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof User) {
                host = (User) principal;
            } else if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                host = userRepository.findByUsername(username).orElse(null);
            }
        }

        if (host == null) {
            System.out.println("❌ Host not found for reject!");
            return ResponseEntity.status(401).build();
        }

        MembershipRequest request = membershipRequestService.rejectRequest(requestId, host, responseMessage);
        return ResponseEntity.ok(request);
    }
}