package com.api.polizas.repository;

import com.api.polizas.entity.RiesgoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiesgoRepository extends JpaRepository<RiesgoEntity, Long> {
    List<RiesgoEntity> findByPolizaId(Long polizaId);
}
