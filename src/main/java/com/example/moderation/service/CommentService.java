package com.example.moderation.service;

import com.example.moderation.DTO.CommentRequestDTO;
import com.example.moderation.DTO.CommentResponseDTO;
import com.example.moderation.DTO.ModeratorDTO;
import com.example.moderation.model.Comment;
import com.example.moderation.model.Exam;
import com.example.moderation.model.Moderator;
import com.example.moderation.repository.CommentRepository;
import com.example.moderation.repository.ExamRepository;
import com.example.moderation.repository.ModeratorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final ExamRepository examRepository;
    private final ModeratorRepository moderatorRepository;

    public CommentService(CommentRepository commentRepository,
                          ExamRepository examRepository,
                          ModeratorRepository moderatorRepository) {
        this.commentRepository = commentRepository;
        this.examRepository = examRepository;
        this.moderatorRepository = moderatorRepository;
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDTO> getCommentsByModeratorEmail(String email) {
        return commentRepository.findByModeratorEmail(email)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDTO> getCommentsByExamId(Long examId) {
        return commentRepository.findByExamId(examId)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDTO> getCommentsByExamIdAndLecturerEmail(Long examId, String lecturerEmail) {
        return commentRepository.findByExamIdAndExamLecturerEmail(examId, lecturerEmail)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    public CommentResponseDTO addCommentForModerator(CommentRequestDTO commentDto, String moderatorEmail) {
        Exam exam = examRepository.findById(commentDto.getExamId())
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        Moderator moderator = moderatorRepository.findByEmail(moderatorEmail)
                .orElseThrow(() -> new RuntimeException("Moderator not found"));

        Comment comment = new Comment();
        comment.setText(commentDto.getText());
        comment.setExam(exam);
        comment.setModerator(moderator);

        Comment savedComment = commentRepository.save(comment);
        return convertToResponseDto(savedComment);
    }

    private CommentResponseDTO convertToResponseDto(Comment comment) {
        ModeratorDTO modDto = null;
        if (comment.getModerator() != null) {
            modDto = new ModeratorDTO(
                    comment.getModerator().getId(),
                    comment.getModerator().getFullName(),
                    comment.getModerator().getEmail(),
                    null,
                    comment.getModerator().getCreatedAt()
            );
        }

        return new CommentResponseDTO(
                comment.getId(),
                comment.getText(),
                comment.getCreatedAt(),
                modDto
        );
    }
}
