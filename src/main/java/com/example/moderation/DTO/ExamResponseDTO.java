package com.example.moderation.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExamResponseDTO {
    private Long id;
    private String title;
    private String fileName;
    private String fileType;
    private Long lecturerId;
    private String lecturerName;  // Optional, if you want lecturer info
}
