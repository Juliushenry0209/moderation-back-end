package com.example.moderation.service;

import com.example.moderation.DTO.ExamDTO;
import com.example.moderation.DTO.ExamResponseDTO;
import com.example.moderation.model.Exam;
import com.example.moderation.model.Lecturer;
import com.example.moderation.repository.ExamRepository;
import com.example.moderation.repository.LecturerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamService {

    private final ExamRepository examRepository;
    private final LecturerRepository lecturerRepository;

    public Exam uploadExam(ExamDTO dto) throws IOException {
        MultipartFile file = dto.getFile();

        if (!file.getContentType().equalsIgnoreCase("application/pdf")) {
            throw new IllegalArgumentException("Only PDF files are allowed");
        }

        Lecturer lecturer = lecturerRepository.findById(dto.getLecturerId())
                .orElseThrow(() -> new IllegalArgumentException("Lecturer not found"));

        Exam exam = Exam.builder()
                .title(dto.getTitle())
                .fileName(file.getOriginalFilename())
                .fileType(file.getContentType())
                .fileData(file.getBytes())
                .lecturer(lecturer)
                .build();

        return examRepository.save(exam);
    }

    private ExamResponseDTO mapToDTO(Exam exam) {
        ExamResponseDTO dto = new ExamResponseDTO();
        dto.setId(exam.getId());
        dto.setTitle(exam.getTitle());
        dto.setFileName(exam.getFileName());
        dto.setFileType(exam.getFileType());
        dto.setLecturerId(exam.getLecturer().getId());
        dto.setLecturerName(exam.getLecturer().getFullName()); // if you want to expose name
        return dto;
    }


    public List<ExamResponseDTO> getAllExams() {
        return examRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ExamResponseDTO> getExamsByLecturerId(Long lecturerId) {
        return examRepository.findByLecturerId(lecturerId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }



    @Transactional(readOnly = true)
    public byte[] getExamFile(Long id) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Exam not found"));

        // Access fileData within transaction to avoid lazy loading issues
        byte[] data = exam.getFileData();

        // Optionally clone byte array to avoid proxy issues
        return data != null ? data.clone() : null;
    }

}
