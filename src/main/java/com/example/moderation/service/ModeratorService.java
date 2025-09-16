package com.example.moderation.service;

import com.example.moderation.model.Moderator;
import com.example.moderation.repository.ModeratorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModeratorService {

    private final ModeratorRepository moderatorRepository;

    public ModeratorService(ModeratorRepository moderatorRepository) {
        this.moderatorRepository = moderatorRepository;
    }

    public List<Moderator> getAllModerators() {
        return moderatorRepository.findAll();
    }

    public Optional<Moderator> getModeratorById(Long id) {
        return moderatorRepository.findById(id);
    }

    public Moderator saveModerator(Moderator moderator) {
        return moderatorRepository.save(moderator);
    }

    public Moderator updateModerator(Long id, Moderator updatedModerator) {
        return moderatorRepository.findById(id)
                .map(moderator -> {
                    moderator.setFullName(updatedModerator.getFullName());
                    moderator.setEmail(updatedModerator.getEmail());
                    moderator.setPassword(updatedModerator.getPassword());
                    return moderatorRepository.save(moderator);
                }).orElseThrow(() -> new RuntimeException("Moderator not found"));
    }

    public void deleteModerator(Long id) {
        moderatorRepository.deleteById(id);
    }
}
