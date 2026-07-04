package com.mosque.community.controller;

import com.mosque.community.entity.Dua;
import com.mosque.community.service.DuaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/duas")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class DuaController {

    private final DuaService duaService;

    @PostMapping
    public ResponseEntity<Dua> createDua(@RequestBody Dua dua, Authentication authentication) {
        Dua saved = duaService.saveDua(dua, authentication.getName());
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/my")
    public ResponseEntity<List<Dua>> getMyDuas(Authentication authentication) {
        List<Dua> duas = duaService.getMyDuas(authentication.getName());
        return ResponseEntity.ok(duas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dua> updateDua(
            @PathVariable Long id,
            @RequestBody Dua dua,
            Authentication authentication) {

        Dua updated = duaService.updateDua(id, dua, authentication.getName());
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDua(@PathVariable Long id, Authentication authentication) {
        duaService.deleteDua(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}