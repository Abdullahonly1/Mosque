package com.mosque.community.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private String area;

    private LocalDateTime createdAt = LocalDateTime.now();

    // ✅ নতুন যোগ করা হয়েছে (Membership Feature)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore   // ← এটা যোগ করো
    private List<MembershipRequest> requests = new ArrayList<>();

    // ✅ নতুন যোগ করা হয়েছে (Host এর মসজিদসমূহ)
    @OneToMany(mappedBy = "host", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore   // ← এটা যোগ করো
    private List<Mosque> ownedMosques = new ArrayList<>();

    // Getter & Setter (আগের মতোই)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // নতুন Getter & Setter
    public List<MembershipRequest> getRequests() {
        return requests;
    }

    public void setRequests(List<MembershipRequest> requests) {
        this.requests = requests;
    }

    // ✅ নতুন মেথড যোগ করা হয়েছে
    public List<Mosque> getOwnedMosques() {
        return ownedMosques;
    }

    public void setOwnedMosques(List<Mosque> ownedMosques) {
        this.ownedMosques = ownedMosques;
    }
}