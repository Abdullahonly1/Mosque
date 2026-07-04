package com.mosque.community.service;

import com.mosque.community.entity.Donation;
import com.mosque.community.entity.Post;
import com.mosque.community.entity.User;
import com.mosque.community.repository.DonationRepository;
import com.mosque.community.repository.PostRepository;
import com.mosque.community.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service

public class DonationService {

    private final DonationRepository donationRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    public DonationService(DonationRepository donationRepository, PostRepository postRepository, UserRepository userRepository) {
        this.donationRepository = donationRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public Donation makeDonation(Long postId, Double amount, String username, String paymentMethod, String transactionId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Donation donation = new Donation();
        donation.setPost(post);
        donation.setUser(user);
        donation.setAmount(amount);
        donation.setPaymentMethod(paymentMethod);
        donation.setTransactionId(transactionId);

        // Update collected amount
        post.setCollectedAmount(post.getCollectedAmount() + amount);
        postRepository.save(post);

        return donationRepository.save(donation);
    }

    public Double getCollectedAmount(Long postId) {
        return donationRepository.getTotalDonatedAmount(postId);
    }
}
