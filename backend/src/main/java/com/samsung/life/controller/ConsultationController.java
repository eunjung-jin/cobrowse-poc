package com.samsung.life.controller;

import com.samsung.life.dto.ConsultationRequestDto;
import com.samsung.life.dto.ConsultationResponseDto;
import com.samsung.life.service.ConsultationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ConsultationResponseDto> createConsultation(
            @Valid @RequestBody ConsultationRequestDto dto) {
        return ResponseEntity.ok(consultationService.createConsultation(dto));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<ConsultationResponseDto>> getPendingConsultations() {
        return ResponseEntity.ok(consultationService.getPendingConsultations());
    }

    @GetMapping("/session/{sessionCode}")
    public ResponseEntity<ConsultationResponseDto> getBySessionCode(@PathVariable String sessionCode) {
        return ResponseEntity.ok(consultationService.getConsultationBySessionCode(sessionCode));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ConsultationResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(consultationService.updateStatus(id, body.get("status")));
    }

    @PatchMapping("/{id}/cobrowse-session")
    public ResponseEntity<ConsultationResponseDto> updateCobrowseSession(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(consultationService.updateCobrowseSession(id, body.get("sessionId")));
    }
}
