//package com.mosque.community.controller;
//
//import com.mosque.community.dto.MosqueDto;
//import com.mosque.community.entity.Mosque;
//import com.mosque.community.entity.User;
//import com.mosque.community.repository.MosqueRepository;
//import com.mosque.community.service.MosqueService;
//import jakarta.annotation.security.PermitAll;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/mosques")
//@CrossOrigin(origins = "http://localhost:5173")
//public class MosqueController {
//
//    private final MosqueService mosqueService;
//    private final MosqueRepository mosqueRepository;
//
//    public MosqueController(MosqueService mosqueService, MosqueRepository mosqueRepository) {
//        this.mosqueService = mosqueService;
//        this.mosqueRepository = mosqueRepository;
//    }
//
//    // HOST দিয়ে নতুন মসজিদ ক্রিয়েট
//    @PostMapping
//    @PreAuthorize("hasRole('HOST')")
//    public ResponseEntity<Mosque> createMosque(@RequestBody MosqueDto dto, Authentication authentication) {
//        String username = authentication.getName();
//        Mosque created = mosqueService.createMosque(dto, username);
//        return ResponseEntity.ok(created);
//    }
//
//    // এরিয়া দিয়ে সার্চ
//    @GetMapping("/search")
//    public ResponseEntity<List<Mosque>> searchByArea(@RequestParam String area) {
//        return ResponseEntity.ok(mosqueService.searchByArea(area));
//    }
//
//    // একটা মসজিদের ডিটেইলস
//    @GetMapping("/{id}")
//    public ResponseEntity<Mosque> getMosque(@PathVariable Long id) {
//        return ResponseEntity.ok(mosqueService.getMosqueById(id));
//    }
//
//    // আমার হোস্ট করা মসজিদগুলো
//    @GetMapping("/my")
//    @PreAuthorize("hasRole('HOST')")
//    public ResponseEntity<List<Mosque>> getMyMosques(Authentication authentication) {
//        return ResponseEntity.ok(mosqueService.getMosquesByHost(authentication.getName()));
//    }
//
//    @GetMapping("/all")
//    @PermitAll
//    public List<Mosque> getAllMosques() {
//        return mosqueRepository.findAll();
//    }
//
//    // ✅ Followers List
//    @GetMapping("/{id}/followers")
//    public ResponseEntity<List<User>> getFollowers(@PathVariable Long id) {
//        return ResponseEntity.ok(mosqueService.getFollowers(id));
//    }
//
//    // ✅ Member Check
//    @GetMapping("/{mosqueId}/is-member")
//    public ResponseEntity<Map<String, Boolean>> isUserMember(
//            @PathVariable Long mosqueId,
//            Authentication authentication) {
//
//        String username = authentication.getName();
//        User user = mosqueService.getUserByUsername(username);
//
//        boolean isMember = mosqueService.isUserMember(mosqueId, user.getId());
//
//        return ResponseEntity.ok(Map.of("isMember", isMember));
//    }
//
//}

package com.mosque.community.controller;

import com.mosque.community.dto.MosqueDto;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.service.MosqueService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mosques")
@CrossOrigin(origins = "http://localhost:5173")
public class MosqueController {

    private final MosqueService mosqueService;
    private final MosqueRepository mosqueRepository;

    public MosqueController(MosqueService mosqueService, MosqueRepository mosqueRepository) {
        this.mosqueService = mosqueService;
        this.mosqueRepository = mosqueRepository;
    }

    // HOST দিয়ে নতুন মসজিদ ক্রিয়েট
    @PostMapping
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<Mosque> createMosque(@RequestBody MosqueDto dto, Authentication authentication) {
        String username = authentication.getName();
        Mosque created = mosqueService.createMosque(dto, username);
        return ResponseEntity.ok(created);
    }

    // এরিয়া দিয়ে সার্চ
    @GetMapping("/search")
    public ResponseEntity<List<Mosque>> searchByArea(@RequestParam String area) {
        return ResponseEntity.ok(mosqueService.searchByArea(area));
    }

    // একটা মসজিদের ডিটেইলস
    @GetMapping("/{id}")
    public ResponseEntity<Mosque> getMosque(@PathVariable Long id) {
        return ResponseEntity.ok(mosqueService.getMosqueById(id));
    }

    // আমার হোস্ট করা মসজিদগুলো
    @GetMapping("/my")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<List<Mosque>> getMyMosques(Authentication authentication) {
        return ResponseEntity.ok(mosqueService.getMosquesByHost(authentication.getName()));
    }

    @GetMapping("/all")
    @PermitAll
    public List<Mosque> getAllMosques() {
        return mosqueRepository.findAll();
    }

    // ✅ Followers List
    @GetMapping("/{id}/followers")
    public ResponseEntity<List<User>> getFollowers(@PathVariable Long id) {
        return ResponseEntity.ok(mosqueService.getFollowers(id));
    }

    // ✅ Member Check
    @GetMapping("/{mosqueId}/is-member")
    public ResponseEntity<Map<String, Boolean>> isUserMember(
            @PathVariable Long mosqueId,
            Authentication authentication) {

        String username = authentication.getName();
        User user = mosqueService.getUserByUsername(username);

        boolean isMember = mosqueService.isUserMember(mosqueId, user.getId());

        return ResponseEntity.ok(Map.of("isMember", isMember));
    }

    // ==================== NEW: PRAYER TIMES UPDATE ====================

    @PutMapping("/{id}/prayer-times")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<?> updatePrayerTimes(
            @PathVariable Long id,
            @RequestBody Map<String, String> prayerTimes,
            Authentication authentication) {

        try {
            String username = authentication.getName();
            Mosque updatedMosque = mosqueService.updatePrayerTimes(id, prayerTimes, username);

            return ResponseEntity.ok(Map.of(
                    "message", "Prayer times updated successfully",
                    "prayerTimes", updatedMosque.getPrayerTimes(),
                    "lastUpdated", updatedMosque.getPrayerTimesLastUpdated()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

}