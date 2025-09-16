package com.example.moderation.service;

import com.example.moderation.model.Department;
import com.example.moderation.model.Lecturer;
import com.example.moderation.repository.DepartmentRepository;
import com.example.moderation.repository.LecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LecturerService {

    private final LecturerRepository lecturerRepository;
    private final DepartmentRepository departmentRepository;

    public LecturerService(LecturerRepository lecturerRepository, DepartmentRepository departmentRepository) {
        this.lecturerRepository = lecturerRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Lecturer> getAllLecturers() {
        return lecturerRepository.findAll();
    }

    public Optional<Lecturer> getLecturerById(Long id) {
        return lecturerRepository.findById(id);
    }

    public Lecturer saveLecturer(Lecturer lecturer) {
        if(lecturer.getDepartment() == null || lecturer.getDepartment().getId() == null)
            throw new RuntimeException("Department must be specified");

        Department department = departmentRepository.findById(lecturer.getDepartment().getId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        lecturer.setDepartment(department);

        return lecturerRepository.save(lecturer);
    }

    public Lecturer updateLecturer(Long id, Lecturer updatedLecturer) {
        return lecturerRepository.findById(id)
                .map(lecturer -> {
                    lecturer.setFullName(updatedLecturer.getFullName());
                    lecturer.setEmail(updatedLecturer.getEmail());

                    if(updatedLecturer.getDepartment() != null && updatedLecturer.getDepartment().getId() != null) {
                        Department department = departmentRepository.findById(updatedLecturer.getDepartment().getId())
                                .orElseThrow(() -> new RuntimeException("Department not found"));
                        lecturer.setDepartment(department);
                    }
                    return lecturerRepository.save(lecturer);
                }).orElseThrow(() -> new RuntimeException("Lecturer not found"));
    }

    public void deleteLecturer(Long id) {
        lecturerRepository.deleteById(id);
    }
}
