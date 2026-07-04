package com.mosque.community.entity;  // ← তোমার entity প্যাকেজের নাম দাও

import java.io.Serializable;
import java.util.Objects;

public class FollowId implements Serializable {  // Serializable দিতে হয় @IdClass এর জন্য

    private Long user;   // Follow entity-তে যে ফিল্ড আছে ঠিক সেই নাম
    private Long mosque;

    // Default constructor (জরুরি)
    public FollowId() {
    }

    public FollowId(Long user, Long mosque) {
        this.user = user;
        this.mosque = mosque;
    }

    // Getter & Setter (Lombok ব্যবহার করলে @Data দিতে পারো)
    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getMosque() {
        return mosque;
    }

    public void setMosque(Long mosque) {
        this.mosque = mosque;
    }

    // equals() এবং hashCode() মাস্ট দিতে হয় (অন্যথায় Hibernate কাজ করবে না)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FollowId followId = (FollowId) o;
        return Objects.equals(user, followId.user) &&
                Objects.equals(mosque, followId.mosque);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, mosque);
    }
}