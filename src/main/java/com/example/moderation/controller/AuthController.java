package com.example.moderation.controller;

import com.example.moderation.DTO.LoginRequest;
import com.example.moderation.DTO.LoginResponseDTO;
import com.example.moderation.security.AppUserDetails;
import com.example.moderation.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No active session");
        }

        AppUserDetails user = (AppUserDetails) session.getAttribute("USER");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not logged in");
        }

        // Return user details — you can customize this DTO as needed
        LoginResponseDTO response = new LoginResponseDTO(
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getLecturerId()
        );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request) {
        Optional<AppUserDetails> userOpt = authService.authenticate(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        AppUserDetails user = userOpt.get();

        // Store user in session
        HttpSession session = request.getSession(true);
        session.setAttribute("USER", user);

        LoginResponseDTO response = new LoginResponseDTO(
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getLecturerId()  // send lecturerId here
        );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }
}
