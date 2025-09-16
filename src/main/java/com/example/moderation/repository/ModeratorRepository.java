package com.example.moderation.repository;

import com.example.moderation.model.Moderator;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ModeratorRepository extends JpaRepository<Moderator, Long> {
    Optional<Moderator> findByEmail(String email);
    Optional<Moderator> findByEmailAndPassword(String email, String password);
}
