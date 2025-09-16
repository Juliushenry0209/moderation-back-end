package com.example.moderation.DTO;

import java.time.LocalDateTime;

public class CommentResponseDTO {

    private Long id;
    private String text;
    private LocalDateTime createdAt;
    private ModeratorDTO moderator;

    public CommentResponseDTO() {}

    public CommentResponseDTO(Long id, String text, LocalDateTime createdAt, ModeratorDTO moderator) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
        this.moderator = moderator;
    }

    // Getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public ModeratorDTO getModerator() { return moderator; }
    public void setModerator(ModeratorDTO moderator) { this.moderator = moderator; }
}
