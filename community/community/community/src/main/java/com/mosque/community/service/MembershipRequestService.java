package com.mosque.community.service;

import com.mosque.community.entity.MembershipRequest;
import com.mosque.community.entity.MembershipRequest.RequestStatus;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import com.mosque.community.repository.MembershipRequestRepository;
import com.mosque.community.repository.MosqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MembershipRequestService {

    private final MembershipRequestRepository membershipRequestRepository;
    private final MosqueRepository mosqueRepository;

    @Transactional
    public MembershipRequest sendRequest(User user, Long mosqueId, String message) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new RuntimeException("Mosque not found"));

        // ইতিমধ্যে Pending রিকোয়েস্ট আছে কিনা চেক
        if (membershipRequestRepository.existsByUserAndMosqueAndStatus(user, mosque, RequestStatus.PENDING)) {
            throw new RuntimeException("You already have a pending request for this mosque");
        }

        MembershipRequest request = new MembershipRequest();
        request.setUser(user);           // ← এটা ঠিকভাবে সেট হচ্ছে
        request.setMosque(mosque);
        request.setMessage(message != null ? message : "");
        request.setStatus(RequestStatus.PENDING);
        request.setRequestDate(LocalDateTime.now());

        return membershipRequestRepository.save(request);
    }

    public List<MembershipRequest> getPendingRequests(Mosque mosque) {
        return membershipRequestRepository.findByMosqueAndStatus(mosque, RequestStatus.PENDING);
    }

    @Transactional
    public MembershipRequest approveRequest(Long requestId, User host, String responseMessage) {
        MembershipRequest request = membershipRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getMosque().getHost().getId().equals(host.getId())) {
            throw new RuntimeException("You are not the host of this mosque");
        }

        request.setStatus(RequestStatus.APPROVED);
        request.setResponseMessage(responseMessage);
        request.setResponseDate(LocalDateTime.now());

        return membershipRequestRepository.save(request);
    }

    @Transactional
    public MembershipRequest rejectRequest(Long requestId, User host, String responseMessage) {
        MembershipRequest request = membershipRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getMosque().getHost().getId().equals(host.getId())) {
            throw new RuntimeException("You are not the host of this mosque");
        }

        request.setStatus(RequestStatus.REJECTED);
        request.setResponseMessage(responseMessage);
        request.setResponseDate(LocalDateTime.now());

        return membershipRequestRepository.save(request);
    }

    public List<MembershipRequest> getUserRequests(User user) {
        return membershipRequestRepository.findByUser(user);
    }

    public List<MembershipRequest> getMosqueRequests(Mosque mosque) {
        return membershipRequestRepository.findByMosque(mosque);
    }
}