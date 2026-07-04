//package com.mosque.community.entity;
//
//import com.fasterxml.jackson.annotation.JsonBackReference;
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.annotation.JsonManagedReference;
//import jakarta.persistence.*;
//import lombok.*;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "mosques")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Mosque {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String name;
//
//    @Column(nullable = false)
//    private String area;
//
//    private String description;
//
//    @ManyToOne
//    @JoinColumn(name = "host_id", nullable = false)
//    // @JsonBackReference  ← এটা কমেন্ট করো বা সরাও (API এর জন্য দরকার)
//    private User host;
//
//    private LocalDateTime createdAt = LocalDateTime.now();
//
//    @OneToMany(mappedBy = "mosque", fetch = FetchType.LAZY)
//    @JsonManagedReference
//    private List<Post> posts = new ArrayList<>();
//
//    @OneToMany(mappedBy = "mosque", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    @JsonIgnore
//    private List<MembershipRequest> membershipRequests = new ArrayList<>();
//
//    @ManyToMany
//    @JoinTable(
//            name = "mosque_members",
//            joinColumns = @JoinColumn(name = "mosque_id"),
//            inverseJoinColumns = @JoinColumn(name = "user_id")
//    )
//    @JsonIgnore
//    private List<User> members = new ArrayList<>();
//
//    // Getter & Setter (host এর জন্য স্পেশাল করে রাখো)
//    public User getHost() {
//        return host;
//    }
//
//    public void setHost(User host) {
//        this.host = host;
//    }
//
//
//}

package com.mosque.community.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "mosques")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mosque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String area;

    private String description;

    @ManyToOne
    @JoinColumn(name = "host_id", nullable = false)
    private User host;

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "mosque", fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Post> posts = new ArrayList<>();

    @OneToMany(mappedBy = "mosque", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<MembershipRequest> membershipRequests = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "mosque_members",
            joinColumns = @JoinColumn(name = "mosque_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonIgnore
    private List<User> members = new ArrayList<>();

    // ==================== NEW: PRAYER TIMES ====================

    @ElementCollection
    @CollectionTable(name = "mosque_prayer_times",
            joinColumns = @JoinColumn(name = "mosque_id"))
    @MapKeyColumn(name = "prayer_name")
    @Column(name = "prayer_time")
    private Map<String, String> prayerTimes = new HashMap<>();

    private LocalDateTime prayerTimesLastUpdated;

    // ==================== GETTERS & SETTERS ====================

    public User getHost() {
        return host;
    }

    public void setHost(User host) {
        this.host = host;
    }

    // Prayer Times Getters & Setters
    public Map<String, String> getPrayerTimes() {
        return prayerTimes;
    }

    public void setPrayerTimes(Map<String, String> prayerTimes) {
        this.prayerTimes = prayerTimes != null ? prayerTimes : new HashMap<>();
    }

    public LocalDateTime getPrayerTimesLastUpdated() {
        return prayerTimesLastUpdated;
    }

    public void setPrayerTimesLastUpdated(LocalDateTime prayerTimesLastUpdated) {
        this.prayerTimesLastUpdated = prayerTimesLastUpdated;
    }
}