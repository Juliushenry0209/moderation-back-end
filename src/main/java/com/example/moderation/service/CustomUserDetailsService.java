package com.example.moderation.service;

import com.example.moderation.model.Lecturer;
import com.example.moderation.repository.LecturerRepository;
import com.example.moderation.security.AppUserDetails;
import com.example.moderation.security.CustomUserDetails;
import com.example.moderation.security.Role;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final LecturerRepository lecturerRepository;

    public CustomUserDetailsService(LecturerRepository lecturerRepository) {
        this.lecturerRepository = lecturerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Lecturer lecturer = lecturerRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        AppUserDetails appUser = new AppUserDetails(
                lecturer.getEmail(),
                lecturer.getFullName(),
                lecturer.getPassword(),
                Role.LECTURER,
                lecturer.getId()   // <-- pass lecturerId here
        );

        return new CustomUserDetails(appUser);
    }
}
