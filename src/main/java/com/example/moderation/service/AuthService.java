package com.example.moderation.service;

import com.example.moderation.model.Lecturer;
import com.example.moderation.model.Moderator;
import com.example.moderation.repository.LecturerRepository;
import com.example.moderation.repository.ModeratorRepository;
import com.example.moderation.security.AppUserDetails;
import com.example.moderation.security.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final LecturerRepository lecturerRepository;
    private final ModeratorRepository moderatorRepository;

    @Autowired
    public AuthService(LecturerRepository lecturerRepository, ModeratorRepository moderatorRepository) {
        this.lecturerRepository = lecturerRepository;
        this.moderatorRepository = moderatorRepository;
    }

    public Optional<AppUserDetails> authenticate(String email, String password) {
        // Check lecturer first
        Optional<Lecturer> lecturer = lecturerRepository.findByEmailAndPassword(email, password);
        if (lecturer.isPresent()) {
            Lecturer l = lecturer.get();
            return Optional.of(new AppUserDetails(
                    l.getEmail(),
                    l.getFullName(),   // Full name
                    l.getPassword(),
                    Role.LECTURER,
                    l.getId()          // <-- pass lecturerId here
            ));
        }

        // Then check moderator
        Optional<Moderator> moderator = moderatorRepository.findByEmailAndPassword(email, password);
        if (moderator.isPresent()) {
            Moderator m = moderator.get();
            return Optional.of(new AppUserDetails(
                    m.getEmail(),
                    m.getFullName(),
                    m.getPassword(),
                    Role.MODERATOR,
                    null                // no lecturerId for moderator
            ));
        }

        // Not found in either
        return Optional.empty();
    }

}
