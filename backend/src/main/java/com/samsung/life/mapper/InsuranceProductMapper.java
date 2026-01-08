package com.samsung.life.mapper;

import com.samsung.life.model.InsuranceProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InsuranceProductMapper {

    List<InsuranceProduct> findAll();

    InsuranceProduct findById(@Param("id") Long id);

    List<InsuranceProduct> findByCategory(@Param("category") String category);

    List<InsuranceProduct> findPopular();

    void insert(InsuranceProduct product);

    void update(InsuranceProduct product);

    void deleteById(@Param("id") Long id);
}
