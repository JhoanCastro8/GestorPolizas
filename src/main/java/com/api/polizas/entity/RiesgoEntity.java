package com.api.polizas.entity;

import com.api.polizas.enums.EstadoRiesgo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "RIESGO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiesgoEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "riesgoSeq"
    )
    @SequenceGenerator(
            name = "riesgoSeq",
            sequenceName = "RIESGO_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID")
    private Long id;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoRiesgo estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "POLIZA_ID")
    private PolizaEntity poliza;
}
