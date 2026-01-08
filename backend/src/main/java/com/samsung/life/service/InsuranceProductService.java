package com.samsung.life.service;

import com.samsung.life.mapper.InsuranceProductMapper;
import com.samsung.life.model.InsuranceProduct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InsuranceProductService {

    private final InsuranceProductMapper productMapper;

    public List<InsuranceProduct> getAllProducts() {
        return productMapper.findAll();
    }

    public List<InsuranceProduct> getProductsByCategory(String category) {
        return productMapper.findByCategory(category);
    }

    public List<InsuranceProduct> getPopularProducts() {
        return productMapper.findPopular();
    }

    public InsuranceProduct getProductById(Long id) {
        InsuranceProduct product = productMapper.findById(id);
        if (product == null) {
            throw new RuntimeException("상품을 찾을 수 없습니다: " + id);
        }
        return product;
    }
}
