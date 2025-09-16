package com.example.moderation.DTO;

public class DepartmentDTO {

    private Long id;
    private String name;
    private Long collegeId;

    public DepartmentDTO() {}

    public DepartmentDTO(Long id, String name, Long collegeId) {
        this.id = id;
        this.name = name;
        this.collegeId = collegeId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getCollegeId() { return collegeId; }
    public void setCollegeId(Long collegeId) { this.collegeId = collegeId; }
}

