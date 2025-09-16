package com.example.moderation.controller;

import com.example.moderation.DTO.DepartmentDTO;
import com.example.moderation.model.College;
import com.example.moderation.model.Department;
import com.example.moderation.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    private DepartmentDTO convertToDTO(Department department) {
        Long collegeId = department.getCollege() != null ? department.getCollege().getId() : null;
        return new DepartmentDTO(department.getId(), department.getName(), collegeId);
    }

    private Department convertToEntity(DepartmentDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());
        if(dto.getCollegeId() != null) {
            College college = new College();
            college.setId(dto.getCollegeId());
            department.setCollege(college);
        }
        return department;
    }

    @GetMapping
    public List<DepartmentDTO> getAllDepartments() {
        return departmentService.getAllDepartments()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id)
                .map(department -> ResponseEntity.ok(convertToDTO(department)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DepartmentDTO createDepartment(@RequestBody DepartmentDTO departmentDTO) {
        Department department = convertToEntity(departmentDTO);
        Department savedDepartment = departmentService.saveDepartment(department);
        return convertToDTO(savedDepartment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO) {
        try {
            Department updatedDepartment = convertToEntity(departmentDTO);
            Department savedDepartment = departmentService.updateDepartment(id, updatedDepartment);
            return ResponseEntity.ok(convertToDTO(savedDepartment));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
