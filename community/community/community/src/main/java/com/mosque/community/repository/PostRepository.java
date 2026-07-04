package com.mosque.community.repository;

import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.Post;
import com.mosque.community.entity.PostType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByMosqueIdOrderByCreatedAtDesc(Long mosqueId);

    List<Post> findByMosqueIdAndPostTypeOrderByCreatedAtDesc(Long mosqueId, PostType postType);

    // সাম্প্রতিক পোস্টগুলো (যেকোনো মসজিদের) — ফলোয়ারদের ফিডের জন্য ব্যবহার করা যাবে
    List<Post> findTop20ByOrderByCreatedAtDesc();


    @Query("SELECT p FROM Post p WHERE p.mosque.id IN :mosqueIds ORDER BY p.createdAt DESC")
    List<Post> findByMosqueIdInOrderByCreatedAtDesc(@Param("mosqueIds") List<Long> mosqueIds);
}
