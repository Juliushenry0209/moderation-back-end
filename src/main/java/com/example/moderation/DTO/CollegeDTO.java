package com.example.moderation.DTO;

public class CollegeDTO {

    private Long id;
    private String name;
    private String code;

    public CollegeDTO() {}

    public CollegeDTO(Long id, String name, String code) {
        this.id = id;
        this.name = name;
        this.code = code;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}
