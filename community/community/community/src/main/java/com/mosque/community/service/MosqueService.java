//package com.mosque.community.service;
//
//import com.mosque.community.dto.MosqueDto;
//import com.mosque.community.entity.Follow;
//import com.mosque.community.entity.MembershipRequest;
//import com.mosque.community.entity.Mosque;
//import com.mosque.community.entity.User;
//import com.mosque.community.repository.FollowRepository;
//import com.mosque.community.repository.MembershipRequestRepository;
//import com.mosque.community.repository.MosqueRepository;
//import com.mosque.community.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class MosqueService {
//
//    private final MosqueRepository mosqueRepository;
//    private final UserRepository userRepository;
//    private final FollowRepository followRepository;
//    private final MembershipRequestRepository membershipRequestRepository;
//
//    public Mosque createMosque(MosqueDto dto, String username) {
//        User host = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("Host not found"));
//
//        Mosque mosque = new Mosque();
//        mosque.setName(dto.getName());
//        mosque.setArea(dto.getArea());
//        mosque.setDescription(dto.getDescription());
//        mosque.setHost(host);
//
//        return mosqueRepository.save(mosque);
//    }
//
//    public List<Mosque> searchByArea(String area) {
//        return mosqueRepository.findByAreaContainingIgnoreCase(area);
//    }
//
//    public Mosque getMosqueById(Long id) {
//        return mosqueRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Mosque not found"));
//    }
//
//    public List<Mosque> getMosquesByHost(String username) {
//        User host = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("Host not found"));
//        return mosqueRepository.findByHost(host);
//    }
//
//    public User getUserByUsername(String username) {
//        return userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    // ✅ সঠিক Membership Check (Repository এর মেথড অনুযায়ী)
//    public boolean isUserMember(Long mosqueId, Long userId) {
//        return membershipRequestRepository.existsByUserIdAndMosqueIdAndStatus(
//                userId, mosqueId, MembershipRequest.RequestStatus.APPROVED);
//    }
//
//    // ✅ Followers List
//    public List<User> getFollowers(Long mosqueId) {
//        Mosque mosque = mosqueRepository.findById(mosqueId)
//                .orElseThrow(() -> new RuntimeException("Mosque not found"));
//
//        return followRepository.findByMosque(mosque)
//                .stream()
//                .map(Follow::getUser)
//                .toList();
//    }
//
//}


package com.mosque.community.service;

import com.mosque.community.dto.MosqueDto;
import com.mosque.community.entity.Follow;
import com.mosque.community.entity.MembershipRequest;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.FollowRepository;
import com.mosque.community.repository.MembershipRequestRepository;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MosqueService {

    private final MosqueRepository mosqueRepository;
    private final UserRepository userRepository;
    private final FollowRepository followRepository;
    private final MembershipRequestRepository membershipRequestRepository;

    public Mosque createMosque(MosqueDto dto, String username) {
        User host = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Host not found"));

        Mosque mosque = new Mosque();
        mosque.setName(dto.getName());
        mosque.setArea(dto.getArea());
        mosque.setDescription(dto.getDescription());
        mosque.setHost(host);

        return mosqueRepository.save(mosque);
    }

    public List<Mosque> searchByArea(String area) {
        return mosqueRepository.findByAreaContainingIgnoreCase(area);
    }

    public Mosque getMosqueById(Long id) {
        return mosqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));
    }

    public List<Mosque> getMosquesByHost(String username) {
        User host = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Host not found"));
        return mosqueRepository.findByHost(host);
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public boolean isUserMember(Long mosqueId, Long userId) {
        return membershipRequestRepository.existsByUserIdAndMosqueIdAndStatus(
                userId, mosqueId, MembershipRequest.RequestStatus.APPROVED);
    }

    public List<User> getFollowers(Long mosqueId) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        return followRepository.findByMosque(mosque)
                .stream()
                .map(Follow::getUser)
                .toList();
    }

    // ==================== NEW: PRAYER TIMES UPDATE ====================

    public Mosque updatePrayerTimes(Long mosqueId, Map<String, String> newPrayerTimes, String username) {
        Mosque mosque = getMosqueById(mosqueId);

        // Security Check: Only host (admin) can update prayer times
        if (!mosque.getHost().getUsername().equals(username)) {
            throw new RuntimeException("You are not authorized to update prayer times for this mosque");
        }

        mosque.setPrayerTimes(newPrayerTimes);
        mosque.setPrayerTimesLastUpdated(LocalDateTime.now());

        return mosqueRepository.save(mosque);
    }

    // Optional: Get prayer times with fallback logic later
    public Map<String, String> getPrayerTimes(Long mosqueId) {
        Mosque mosque = getMosqueById(mosqueId);
        return mosque.getPrayerTimes();
    }
}