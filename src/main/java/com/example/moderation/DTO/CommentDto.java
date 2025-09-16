package com.example.moderation.DTO;

import java.time.LocalDateTime;

public class CommentDto {

    private Long id;
    private String text;
    private Long examId;
    private LocalDateTime createdAt;

    public CommentDto() {}

    public CommentDto(Long id, String text, Long examId, LocalDateTime createdAt) {
        this.id = id;
        this.text = text;
        this.examId = examId;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
