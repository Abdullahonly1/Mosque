package com.mosque.community.repository;

import com.mosque.community.entity.Dua;
import com.mosque.community.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DuaRepository extends JpaRepository<Dua, Long> {

    List<Dua> findByUserOrderByCreatedAtDesc(User user);

    void deleteByIdAndUser(Long id, User user);
}