package com.api.polizas.entity;

import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.TipoPoliza;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "POLIZA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolizaEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "polizaSeq"
    )
    @SequenceGenerator(
            name = "polizaSeq",
            sequenceName = "POLIZA_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID")
    private Long id;

    @Column(name = "NUMERO_POLIZA")
    private String numeroPoliza;

    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;

    @Column(name = "CANON_MENSUAL")
    private BigDecimal canonMensual;

    @Column(name = "VALOR_PRIMA")
    private BigDecimal valorPrima;

    @Column(name = "FECHA_INICIO")
    private LocalDate fechaInicio;

    @Column(name = "FECHA_FIN")
    private LocalDate fechaFin;

    @OneToMany(
            mappedBy = "poliza",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<RiesgoEntity> riesgos;
}
