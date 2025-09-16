package com.example.moderation.service;

import com.example.moderation.model.College;
import com.example.moderation.model.Department;
import com.example.moderation.repository.CollegeRepository;
import com.example.moderation.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final CollegeRepository collegeRepository;

    public DepartmentService(DepartmentRepository departmentRepository, CollegeRepository collegeRepository) {
        this.departmentRepository = departmentRepository;
        this.collegeRepository = collegeRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public Department saveDepartment(Department department) {
        if(department.getCollege() != null && department.getCollege().getId() != null) {
            College college = collegeRepository.findById(department.getCollege().getId())
                    .orElseThrow(() -> new RuntimeException("College not found"));
            department.setCollege(college);
        } else {
            throw new RuntimeException("College must be specified");
        }
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department updatedDepartment) {
        return departmentRepository.findById(id)
                .map(department -> {
                    department.setName(updatedDepartment.getName());
                    if(updatedDepartment.getCollege() != null && updatedDepartment.getCollege().getId() != null) {
                        College college = collegeRepository.findById(updatedDepartment.getCollege().getId())
                                .orElseThrow(() -> new RuntimeException("College not found"));
                        department.setCollege(college);
                    }
                    return departmentRepository.save(department);
                }).orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}
