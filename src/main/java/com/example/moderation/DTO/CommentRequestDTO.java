package com.example.moderation.DTO;

public class CommentRequestDTO {
    private String text;
    private Long examId;

    public CommentRequestDTO() {}

    public CommentRequestDTO(String text, Long examId) {
        this.text = text;
        this.examId = examId;
    }

    // getters and setters
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }
}
