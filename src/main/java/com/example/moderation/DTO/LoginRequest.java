package com.example.moderation.DTO;

import com.example.moderation.security.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    private String email;
    private String password;
  //  private Role role;  // since your AuthService needs Role to authenticate
}
