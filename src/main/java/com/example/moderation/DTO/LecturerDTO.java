package com.example.moderation.DTO;

public class LecturerDTO {

    private Long id;
    private String fullName;
    private String email;
    private Long departmentId;

    public LecturerDTO() {}

    public LecturerDTO(Long id, String fullName, String email, Long departmentId) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.departmentId = departmentId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
}
