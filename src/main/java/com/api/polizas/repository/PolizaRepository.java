package com.api.polizas.repository;

import com.api.polizas.entity.PolizaEntity;
import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.TipoPoliza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PolizaRepository extends JpaRepository<PolizaEntity, Long> {
    List<PolizaEntity> findByTipoAndEstado(
            TipoPoliza tipo,
            EstadoPoliza estado
    );
}
