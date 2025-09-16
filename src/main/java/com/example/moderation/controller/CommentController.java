package com.example.moderation.controller;

import com.example.moderation.DTO.CommentRequestDTO;
import com.example.moderation.DTO.CommentResponseDTO;
import com.example.moderation.security.AppUserDetails;
import com.example.moderation.service.CommentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // New endpoint: get comments for logged-in user
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByExam(@PathVariable Long examId, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return ResponseEntity.status(401).build();
        }

        AppUserDetails user = (AppUserDetails) session.getAttribute("USER");
        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        String lecturerEmail = user.getEmail();

        List<CommentResponseDTO> comments = commentService.getCommentsByExamIdAndLecturerEmail(examId, lecturerEmail);
        return ResponseEntity.ok(comments);
    }


    // Add a comment - associate with logged-in user (moderator)
    @PostMapping
    public ResponseEntity<CommentResponseDTO> addComment(@RequestBody CommentRequestDTO commentDto, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return ResponseEntity.status(401).build();
        }
        AppUserDetails user = (AppUserDetails) session.getAttribute("USER");
        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        CommentResponseDTO savedComment = commentService.addCommentForModerator(commentDto, user.getEmail());
        return ResponseEntity.ok(savedComment);
    }
}
