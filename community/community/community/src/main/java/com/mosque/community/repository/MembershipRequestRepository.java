package com.mosque.community.repository;

import com.mosque.community.entity.MembershipRequest;
import com.mosque.community.entity.MembershipRequest.RequestStatus;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipRequestRepository extends JpaRepository<MembershipRequest, Long> {

    // একজন ইউজারের সব রিকোয়েস্ট
    List<MembershipRequest> findByUser(User user);

    // একটা মসজিদের সব রিকোয়েস্ট
    List<MembershipRequest> findByMosque(Mosque mosque);

    // মসজিদের Pending রিকোয়েস্ট (Host দেখবে)
    List<MembershipRequest> findByMosqueAndStatus(Mosque mosque, RequestStatus status);

    // একজন ইউজার কোনো মসজিদে আগে রিকোয়েস্ট করেছে কিনা চেক
    boolean existsByUserAndMosque(User user, Mosque mosque);

    // Pending রিকোয়েস্ট আছে কিনা চেক
    boolean existsByUserAndMosqueAndStatus(User user, Mosque mosque, RequestStatus status);

    boolean existsByUserIdAndMosqueIdAndStatus(Long userId, Long mosqueId, MembershipRequest.RequestStatus status);
}