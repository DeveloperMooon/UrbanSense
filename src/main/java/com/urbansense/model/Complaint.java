package com.urbansense.model;

import java.time.LocalDateTime;

public class Complaint {
    private int id;
    private String title;
    private String category;
    private String description;
    private String location;
    private String status;
    private LocalDateTime createdAt;

    public Complaint() {}

    public Complaint(String title, String category, String description, String location) {
        this.title = title;
        this.category = category;
        this.description = description;
        this.location = location;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
