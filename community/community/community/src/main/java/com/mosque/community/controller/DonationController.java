package com.mosque.community.controller;

import com.mosque.community.entity.Donation;
import com.mosque.community.service.DonationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/donations")

public class DonationController {

    private final DonationService donationService;

    public DonationController(DonationService donationService) {
        this.donationService = donationService;
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Donation> makeDonation(
            @RequestParam Long postId,
            @RequestParam Double amount,
            @RequestParam String paymentMethod,
            @RequestParam(required = false) String transactionId,
            Authentication authentication) {

        String username = authentication.getName();
        Donation donation = donationService.makeDonation(postId, amount, username, paymentMethod, transactionId);
        return ResponseEntity.ok(donation);
    }
}