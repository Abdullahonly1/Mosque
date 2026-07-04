package com.mosque.community.repository;

import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MosqueRepository extends JpaRepository<Mosque, Long> {

    List<Mosque> findByAreaContainingIgnoreCase(String area);

    List<Mosque> findByHost(User host);

    Optional<Mosque> findByNameAndArea(String name, String area);

    // ✅ নতুন যোগ করা হয়েছে (Member Check এর জন্য)
    boolean existsByIdAndMembersId(Long mosqueId, Long userId);
}