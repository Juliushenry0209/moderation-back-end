package com.example.moderation.security;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class AppUserDetails {

    private String email;
    private String fullName;

    @JsonIgnore
    private String password;

    private Role role;

    private Long lecturerId; // new field for lecturer ID

    public AppUserDetails(String email, String fullName, String password, Role role, Long lecturerId) {
        this.email = email;
        this.fullName = fullName;
        this.password = password;
        this.role = role;
        this.lecturerId = lecturerId;
    }

    // Getters
    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public Long getLecturerId() {
        return lecturerId;
    }

    // Setters (optional)
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setLecturerId(Long lecturerId) {
        this.lecturerId = lecturerId;
    }
}
