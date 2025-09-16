package com.example.moderation.DTO;

public class CourseDTO {

    private Long id;
    private String name;
    private String code;
    private int creditHours;
    private Long departmentId;
    private Long lecturerId;

    public CourseDTO() {}

    public CourseDTO(Long id, String name, String code, int creditHours, Long departmentId, Long lecturerId) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.creditHours = creditHours;
        this.departmentId = departmentId;
        this.lecturerId = lecturerId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getLecturerId() { return lecturerId; }
    public void setLecturerId(Long lecturerId) { this.lecturerId = lecturerId; }
}
