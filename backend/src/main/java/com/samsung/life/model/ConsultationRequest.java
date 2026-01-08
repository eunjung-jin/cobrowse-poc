package com.samsung.life.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationRequest {

    private Long id;
    private String customerName;
    private String phoneNumber;
    private String email;
    private String productCategory;
    private String inquiryContent;
    private String status;
    private String cobrowseSessionId;
    private String cobrowseSessionCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
