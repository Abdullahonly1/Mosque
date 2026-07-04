package com.mosque.community.service;

import com.mosque.community.entity.Dua;
import com.mosque.community.entity.User;
import com.mosque.community.repository.DuaRepository;
import com.mosque.community.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DuaService {

    private final DuaRepository duaRepository;
    private final UserRepository userRepository;

    public Dua saveDua(Dua dua, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        dua.setUser(user);
        return duaRepository.save(dua);
    }

    public List<Dua> getMyDuas(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return duaRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public Dua updateDua(Long id, Dua updatedDua, String username) {
        Dua existing = duaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dua not found"));

        if (!existing.getUser().getUsername().equals(username)) {
            throw new RuntimeException("You can only edit your own duas");
        }

        existing.setTitle(updatedDua.getTitle());
        existing.setArabic(updatedDua.getArabic());
        existing.setTranslation(updatedDua.getTranslation());
        existing.setReference(updatedDua.getReference());
        existing.setCategory(updatedDua.getCategory());

        return duaRepository.save(existing);
    }

    public void deleteDua(Long id, String username) {
        Dua dua = duaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dua not found"));

        if (!dua.getUser().getUsername().equals(username)) {
            throw new RuntimeException("You can only delete your own duas");
        }

        duaRepository.delete(dua);
    }
}