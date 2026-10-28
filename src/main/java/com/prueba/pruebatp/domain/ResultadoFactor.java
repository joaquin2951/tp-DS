package com.prueba.pruebatp.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "RESULTADO_FACTOR")
public class ResultadoFactor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idResultadoFactor")
    private int idResultadoFactor;

    @Column(name = "puntajeObtenido", nullable = false)
    private Double puntajeObtenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCuestionario", nullable = false)
    private Cuestionario cuestionario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "nro_orden",  nullable = false),
            @JoinColumn(name = "id_competencia",  nullable = false)
    })
    private Factor factor;
}
