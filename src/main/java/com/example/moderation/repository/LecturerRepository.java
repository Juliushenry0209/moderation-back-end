package com.example.moderation.repository;

import com.example.moderation.model.Lecturer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LecturerRepository extends JpaRepository<Lecturer, Long> {
    Optional<Lecturer> findByEmail(String email);
    Optional<Lecturer> findByEmailAndPassword(String email, String password);
}
