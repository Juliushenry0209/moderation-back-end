package com.example.moderation.controller;

import com.example.moderation.DTO.CollegeDTO;
import com.example.moderation.model.College;
import com.example.moderation.service.CollegeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    private CollegeDTO convertToDTO(College college) {
        return new CollegeDTO(college.getId(), college.getName(), college.getCode());
    }

    private College convertToEntity(CollegeDTO dto) {
        College college = new College();
        college.setName(dto.getName());
        college.setCode(dto.getCode());
        return college;
    }

    @GetMapping
    public List<CollegeDTO> getAllColleges() {
        return collegeService.getAllColleges()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CollegeDTO> getCollegeById(@PathVariable Long id) {
        return collegeService.getCollegeById(id)
                .map(college -> ResponseEntity.ok(convertToDTO(college)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CollegeDTO createCollege(@RequestBody CollegeDTO collegeDTO) {
        College college = convertToEntity(collegeDTO);
        College savedCollege = collegeService.saveCollege(college);
        return convertToDTO(savedCollege);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CollegeDTO> updateCollege(@PathVariable Long id, @RequestBody CollegeDTO collegeDTO) {
        try {
            College updatedCollege = convertToEntity(collegeDTO);
            College savedCollege = collegeService.updateCollege(id, updatedCollege);
            return ResponseEntity.ok(convertToDTO(savedCollege));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCollege(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return ResponseEntity.noContent().build();
    }
}
