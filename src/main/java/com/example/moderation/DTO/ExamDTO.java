package com.example.moderation.DTO;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExamDTO {

    private String title;
    private MultipartFile file;
    private Long lecturerId;
}
