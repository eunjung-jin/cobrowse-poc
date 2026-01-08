package com.samsung.life.service;

import com.samsung.life.dto.ConsultationRequestDto;
import com.samsung.life.dto.ConsultationResponseDto;
import com.samsung.life.mapper.ConsultationRequestMapper;
import com.samsung.life.model.ConsultationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRequestMapper consultationMapper;

    @Transactional
    public ConsultationResponseDto createConsultation(ConsultationRequestDto dto) {
        String sessionCode = generateSessionCode();

        ConsultationRequest request = ConsultationRequest.builder()
                .customerName(dto.getCustomerName())
                .phoneNumber(dto.getPhoneNumber())
                .email(dto.getEmail())
                .productCategory(dto.getProductCategory())
                .inquiryContent(dto.getInquiryContent())
                .cobrowseSessionCode(sessionCode)
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();

        consultationMapper.insert(request);
        return toResponseDto(request);
    }

    public List<ConsultationResponseDto> getPendingConsultations() {
        return consultationMapper.findByStatus("PENDING")
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public ConsultationResponseDto getConsultationBySessionCode(String sessionCode) {
        ConsultationRequest request = consultationMapper.findBySessionCode(sessionCode);
        if (request == null) {
            throw new RuntimeException("상담 요청을 찾을 수 없습니다");
        }
        return toResponseDto(request);
    }

    @Transactional
    public ConsultationResponseDto updateStatus(Long id, String status) {
        consultationMapper.updateStatus(id, status);
        ConsultationRequest request = consultationMapper.findById(id);
        if (request == null) {
            throw new RuntimeException("상담 요청을 찾을 수 없습니다");
        }
        return toResponseDto(request);
    }

    @Transactional
    public ConsultationResponseDto updateCobrowseSession(Long id, String sessionId) {
        consultationMapper.updateCobrowseSession(id, sessionId);
        ConsultationRequest request = consultationMapper.findById(id);
        if (request == null) {
            throw new RuntimeException("상담 요청을 찾을 수 없습니다");
        }
        return toResponseDto(request);
    }

    private String generateSessionCode() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private ConsultationResponseDto toResponseDto(ConsultationRequest request) {
        return ConsultationResponseDto.builder()
                .id(request.getId())
                .customerName(request.getCustomerName())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .productCategory(request.getProductCategory())
                .inquiryContent(request.getInquiryContent())
                .status(request.getStatus())
                .cobrowseSessionCode(request.getCobrowseSessionCode())
                .createdAt(request.getCreatedAt())
                .build();
    }
}
