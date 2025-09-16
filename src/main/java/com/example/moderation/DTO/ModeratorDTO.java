package com.example.moderation.DTO;

import java.time.LocalDateTime;

public class ModeratorDTO {

    private Long id;
    private String fullName;
    private String email;
    private String password;
    private LocalDateTime createdAt;

    public ModeratorDTO() {}

    public ModeratorDTO(Long id, String fullName, String email,  String password, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;

        this.password = password;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }



    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

