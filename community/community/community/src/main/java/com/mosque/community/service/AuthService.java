package com.mosque.community.service;

import com.mosque.community.dto.AuthRequest;
import com.mosque.community.dto.AuthResponse;
import com.mosque.community.dto.RegisterRequest;
import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.Role;
import com.mosque.community.entity.User;
import com.mosque.community.repository.MosqueRepository;
import com.mosque.community.repository.UserRepository;
import com.mosque.community.util.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final MosqueRepository mosqueRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository,
                       MosqueRepository mosqueRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider,
                       AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.mosqueRepository = mosqueRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setArea(request.getArea() != null ? request.getArea() : "Unknown");

        if (request.getRole() != null) {
            user.setRole(request.getRole());
        } else {
            user.setRole(Role.USER);
        }

        User savedUser = userRepository.save(user);

        // ✅ HOST হলে অটো মসজিদ তৈরি
        if (savedUser.getRole() == Role.HOST) {
            Mosque mosque = new Mosque();
            mosque.setName(savedUser.getUsername() + "'s Mosque");
            mosque.setArea(savedUser.getArea());
            mosque.setDescription("এটি " + savedUser.getUsername() + " এর ডিফল্ট মসজিদ");
            mosque.setHost(savedUser);
            mosqueRepository.save(mosque);
        }

        String token = jwtTokenProvider.generateToken(savedUser.getUsername());

        return new AuthResponse(token, savedUser.getUsername(), savedUser.getRole().name());
    }

    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        String token = jwtTokenProvider.generateToken(authentication.getName());

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }
}