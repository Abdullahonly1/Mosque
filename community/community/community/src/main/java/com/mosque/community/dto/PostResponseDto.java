package com.mosque.community.dto;

import com.mosque.community.entity.Mosque;
import com.mosque.community.entity.PostType;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostResponseDto {
    private Long id;
    private Long mosqueId;
    private String mosqueName;
    private PostType postType;
    private String title;
    private String content;   // JSON string
    private String imageUrl;
    private LocalDateTime createdAt;


    public PostResponseDto(Long id, Long mosqueId, String mosqueName, PostType postType, String title, String content, String imageUrl, LocalDateTime createdAt) {
        this.id = id;
        this.mosqueId = mosqueId;
        this.mosqueName = mosqueName;
        this.postType = postType;
        this.title = title;
        this.content = content;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMosqueId() {
        return mosqueId;
    }

    public void setMosqueId(Long mosqueId) {
        this.mosqueId = mosqueId;
    }

    public String getMosqueName() {
        return mosqueName;
    }

    public void setMosqueName(String mosqueName) {
        this.mosqueName = mosqueName;
    }

    public PostType getPostType() {
        return postType;
    }

    public void setPostType(PostType postType) {
        this.postType = postType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}