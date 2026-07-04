package com.mosque.community.repository;

import com.mosque.community.entity.Follow;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {   // Long ID ব্যবহার করো

    boolean existsByUserAndMosque(User user, Mosque mosque);

    void deleteByUserAndMosque(User user, Mosque mosque);

    List<Follow> findByUser(User user);

    List<Follow> findByMosque(Mosque mosque);

    Optional<Follow> findByUserAndMosque(User user, Mosque mosque);

    long countByUser(User user);

    long countByMosque(Mosque mosque);

    List<Mosque> findMosquesByUser(User user);

    // এই মেথডটা রাখতে পারো, কিন্তু উপরের existsByUserAndMosque ব্যবহার করবো
    boolean existsByUserIdAndMosqueId(Long userId, Long mosqueId);
}