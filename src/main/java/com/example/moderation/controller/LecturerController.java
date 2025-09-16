package com.example.moderation.controller;

import com.example.moderation.DTO.LecturerDTO;
import com.example.moderation.model.Department;
import com.example.moderation.model.Lecturer;
import com.example.moderation.service.LecturerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lecturers")
public class LecturerController {

    private final LecturerService lecturerService;

    public LecturerController(LecturerService lecturerService) {
        this.lecturerService = lecturerService;
    }

    private LecturerDTO convertToDTO(Lecturer lecturer) {
        Long departmentId = lecturer.getDepartment() != null ? lecturer.getDepartment().getId() : null;
        return new LecturerDTO(lecturer.getId(), lecturer.getFullName(), lecturer.getEmail(), departmentId);
    }

    private Lecturer convertToEntity(LecturerDTO dto) {
        Lecturer lecturer = new Lecturer();
        lecturer.setFullName(dto.getFullName());
        lecturer.setEmail(dto.getEmail());
        if(dto.getDepartmentId() != null) {
            Department department = new Department();
            department.setId(dto.getDepartmentId());
            lecturer.setDepartment(department);
        }
        return lecturer;
    }

    @GetMapping
    public List<LecturerDTO> getAllLecturers() {
        return lecturerService.getAllLecturers()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LecturerDTO> getLecturerById(@PathVariable Long id) {
        return lecturerService.getLecturerById(id)
                .map(lecturer -> ResponseEntity.ok(convertToDTO(lecturer)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LecturerDTO createLecturer(@RequestBody LecturerDTO lecturerDTO) {
        Lecturer lecturer = convertToEntity(lecturerDTO);
        Lecturer savedLecturer = lecturerService.saveLecturer(lecturer);
        return convertToDTO(savedLecturer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LecturerDTO> updateLecturer(@PathVariable Long id, @RequestBody LecturerDTO lecturerDTO) {
        try {
            Lecturer updatedLecturer = convertToEntity(lecturerDTO);
            Lecturer savedLecturer = lecturerService.updateLecturer(id, updatedLecturer);
            return ResponseEntity.ok(convertToDTO(savedLecturer));
        } catch(RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLecturer(@PathVariable Long id) {
        lecturerService.deleteLecturer(id);
        return ResponseEntity.noContent().build();
    }
}
