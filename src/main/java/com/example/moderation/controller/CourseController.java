package com.example.moderation.controller;

import com.example.moderation.DTO.CourseDTO;
import com.example.moderation.model.Course;
import com.example.moderation.model.Department;
import com.example.moderation.model.Lecturer;
import com.example.moderation.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    private CourseDTO convertToDTO(Course course) {
        Long departmentId = course.getDepartment() != null ? course.getDepartment().getId() : null;
        Long lecturerId = course.getLecturer() != null ? course.getLecturer().getId() : null;

        return new CourseDTO(course.getId(), course.getName(), course.getCode(),
                course.getCreditHours(), departmentId, lecturerId);
    }

    private Course convertToEntity(CourseDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setCode(dto.getCode());
        course.setCreditHours(dto.getCreditHours());

        if(dto.getDepartmentId() != null) {
            Department department = new Department();
            department.setId(dto.getDepartmentId());
            course.setDepartment(department);
        }

        if(dto.getLecturerId() != null) {
            Lecturer lecturer = new Lecturer();
            lecturer.setId(dto.getLecturerId());
            course.setLecturer(lecturer);
        }

        return course;
    }

    @GetMapping
    public List<CourseDTO> getAllCourses() {
        return courseService.getAllCourses()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(course -> ResponseEntity.ok(convertToDTO(course)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CourseDTO createCourse(@RequestBody CourseDTO courseDTO) {
        Course course = convertToEntity(courseDTO);
        Course savedCourse = courseService.saveCourse(course);
        return convertToDTO(savedCourse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable Long id, @RequestBody CourseDTO courseDTO) {
        try {
            Course updatedCourse = convertToEntity(courseDTO);
            Course savedCourse = courseService.updateCourse(id, updatedCourse);
            return ResponseEntity.ok(convertToDTO(savedCourse));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}

