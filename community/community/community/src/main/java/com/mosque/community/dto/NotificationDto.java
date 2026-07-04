package com.mosque.community.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationDto {
    private Long id;
    private Long mosqueId;
    private String mosqueName;   // optional — frontend এ দেখানোর জন্য
    private String message;
    private boolean isRead;
    private LocalDateTime createdAt;


    public NotificationDto(Long id, Long mosqueId, String mosqueName, String message, boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.mosqueId = mosqueId;
        this.mosqueName = mosqueName;
        this.message = message;
        this.isRead = isRead;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
