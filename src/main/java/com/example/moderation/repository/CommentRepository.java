package com.example.moderation.repository;

import com.example.moderation.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Fetch comments with moderators eagerly
    @Query("SELECT c FROM Comment c JOIN FETCH c.moderator WHERE c.exam.id = :examId")
    List<Comment> findByExamId(@Param("examId") Long examId);

    @Query("SELECT c FROM Comment c JOIN FETCH c.moderator WHERE c.moderator.email = :email")
    List<Comment> findByModeratorEmail(@Param("email") String email);

    @Query("SELECT c FROM Comment c JOIN FETCH c.moderator WHERE c.exam.id = :examId AND c.exam.lecturer.email = :lecturerEmail")
    List<Comment> findByExamIdAndExamLecturerEmail(@Param("examId") Long examId, @Param("lecturerEmail") String lecturerEmail);
}
