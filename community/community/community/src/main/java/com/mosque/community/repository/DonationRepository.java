package com.mosque.community.repository;

import com.mosque.community.entity.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {

    List<Donation> findByPostId(Long postId);

    // সঠিক উপায় — @Query annotation ব্যবহার করো
    @Query("SELECT COALESCE(SUM(d.amount), 0.0) FROM Donation d WHERE d.post.id = :postId")
    Double getTotalDonatedAmount(@Param("postId") Long postId);
}