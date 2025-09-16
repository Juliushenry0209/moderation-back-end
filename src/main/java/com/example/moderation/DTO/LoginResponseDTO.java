package com.example.moderation.DTO;

import com.example.moderation.security.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private String email;
    private String fullName;
    private Role role;
    private Long lecturerId;
}
