package com.example.moderation.service;

import com.example.moderation.model.Course;
import com.example.moderation.model.Department;
import com.example.moderation.model.Lecturer;
import com.example.moderation.repository.CourseRepository;
import com.example.moderation.repository.DepartmentRepository;
import com.example.moderation.repository.LecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final LecturerRepository lecturerRepository;

    public CourseService(CourseRepository courseRepository,
                         DepartmentRepository departmentRepository,
                         LecturerRepository lecturerRepository) {
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
        this.lecturerRepository = lecturerRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course saveCourse(Course course) {
        if(course.getDepartment() == null || course.getDepartment().getId() == null)
            throw new RuntimeException("Department must be specified");
        if(course.getLecturer() == null || course.getLecturer().getId() == null)
            throw new RuntimeException("Lecturer must be specified");

        Department department = departmentRepository.findById(course.getDepartment().getId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        Lecturer lecturer = lecturerRepository.findById(course.getLecturer().getId())
                .orElseThrow(() -> new RuntimeException("Lecturer not found"));

        course.setDepartment(department);
        course.setLecturer(lecturer);

        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        return courseRepository.findById(id)
                .map(course -> {
                    course.setName(updatedCourse.getName());
                    course.setCode(updatedCourse.getCode());
                    course.setCreditHours(updatedCourse.getCreditHours());

                    if(updatedCourse.getDepartment() != null && updatedCourse.getDepartment().getId() != null) {
                        Department department = departmentRepository.findById(updatedCourse.getDepartment().getId())
                                .orElseThrow(() -> new RuntimeException("Department not found"));
                        course.setDepartment(department);
                    }

                    if(updatedCourse.getLecturer() != null && updatedCourse.getLecturer().getId() != null) {
                        Lecturer lecturer = lecturerRepository.findById(updatedCourse.getLecturer().getId())
                                .orElseThrow(() -> new RuntimeException("Lecturer not found"));
                        course.setLecturer(lecturer);
                    }

                    return courseRepository.save(course);
                }).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
