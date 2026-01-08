package com.samsung.life.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceProduct {

    private Long id;
    private String name;
    private String category;
    private String description;
    private Integer monthlyPremium;
    private String coverageAmount;
    private String imageUrl;
    private String features;
    private Boolean isPopular;
}
