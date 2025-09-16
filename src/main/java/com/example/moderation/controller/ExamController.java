package com.example.moderation.controller;

import com.example.moderation.DTO.ExamDTO;
import com.example.moderation.DTO.ExamResponseDTO;
import com.example.moderation.model.Exam;
import com.example.moderation.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
@CrossOrigin
public class ExamController {

    private final ExamService examService;

    @PostMapping
    public ResponseEntity<Exam> uploadExam(@ModelAttribute ExamDTO dto) {
        try {
            Exam saved = examService.uploadExam(dto);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<ExamResponseDTO>> getAllExams() {
        return ResponseEntity.ok(examService.getAllExams());
    }

    @GetMapping("/lecturer/{lecturerId}")
    public ResponseEntity<List<ExamResponseDTO>> getExamsByLecturer(@PathVariable Long lecturerId) {
        return ResponseEntity.ok(examService.getExamsByLecturerId(lecturerId));
    }


    //for inline view

    @GetMapping("/{id}/file")
    public ResponseEntity<byte[]> viewExamInline(@PathVariable Long id) {
        byte[] data = examService.getExamFile(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=exam_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(data);
    }

// for pdf download

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadExam(@PathVariable Long id) {
        byte[] data = examService.getExamFile(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=exam_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(data);
    }


}
