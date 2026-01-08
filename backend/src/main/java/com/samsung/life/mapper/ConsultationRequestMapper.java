package com.samsung.life.mapper;

import com.samsung.life.model.ConsultationRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConsultationRequestMapper {

    List<ConsultationRequest> findAll();

    ConsultationRequest findById(@Param("id") Long id);

    List<ConsultationRequest> findByStatus(@Param("status") String status);

    ConsultationRequest findBySessionCode(@Param("sessionCode") String sessionCode);

    void insert(ConsultationRequest request);

    void update(ConsultationRequest request);

    void updateStatus(@Param("id") Long id, @Param("status") String status);

    void updateCobrowseSession(@Param("id") Long id, @Param("sessionId") String sessionId);
}
