package com.example.moderation.controller;

import com.example.moderation.DTO.ModeratorDTO;
import com.example.moderation.model.Moderator;
import com.example.moderation.service.ModeratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/moderators")
public class ModeratorController {

    private final ModeratorService moderatorService;

    public ModeratorController(ModeratorService moderatorService) {
        this.moderatorService = moderatorService;
    }

    private ModeratorDTO convertToDTO(Moderator moderator) {
        return new ModeratorDTO(
                moderator.getId(),
                moderator.getFullName(),
                moderator.getEmail(),
                null, // Do NOT send password in DTO response
                moderator.getCreatedAt()
        );
    }

    private Moderator convertToEntity(ModeratorDTO dto) {
        Moderator moderator = new Moderator();
        moderator.setFullName(dto.getFullName());
        moderator.setEmail(dto.getEmail());
        moderator.setPassword(dto.getPassword());  // Password should be encoded in real app
        return moderator;
    }

    @GetMapping
    public List<ModeratorDTO> getAllModerators() {
        return moderatorService.getAllModerators()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModeratorDTO> getModeratorById(@PathVariable Long id) {
        return moderatorService.getModeratorById(id)
                .map(moderator -> ResponseEntity.ok(convertToDTO(moderator)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ModeratorDTO createModerator(@RequestBody ModeratorDTO moderatorDTO) {
        Moderator moderator = convertToEntity(moderatorDTO);
        Moderator savedModerator = moderatorService.saveModerator(moderator);
        return convertToDTO(savedModerator);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModeratorDTO> updateModerator(@PathVariable Long id, @RequestBody ModeratorDTO moderatorDTO) {
        try {
            Moderator updatedModerator = convertToEntity(moderatorDTO);
            Moderator savedModerator = moderatorService.updateModerator(id, updatedModerator);
            return ResponseEntity.ok(convertToDTO(savedModerator));
        } catch(RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModerator(@PathVariable Long id) {
        moderatorService.deleteModerator(id);
        return ResponseEntity.noContent().build();
    }
}
