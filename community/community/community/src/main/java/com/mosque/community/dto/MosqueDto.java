package com.mosque.community.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class MosqueDto {
    private String name;
    private String area;
    private String description;

    private Map<String, String> prayerTimes;
    private LocalDateTime prayerTimesLastUpdated;

    public MosqueDto(String name, String area, String description) {
        this.name = name;
        this.area = area;
        this.description = description;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, String> getPrayerTimes() { return prayerTimes; }
    public void setPrayerTimes(Map<String, String> prayerTimes) { this.prayerTimes = prayerTimes; }

    public LocalDateTime getPrayerTimesLastUpdated() { return prayerTimesLastUpdated; }
    public void setPrayerTimesLastUpdated(LocalDateTime prayerTimesLastUpdated) { this.prayerTimesLastUpdated = prayerTimesLastUpdated; }
}
