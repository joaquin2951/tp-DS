package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.jpa.ResultadoCompetenciaId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "RESULTADO_COMPETENCIA")
public class ResultadoCompetencia{
    @EmbeddedId
    private ResultadoCompetenciaId resultadoCompetenciaId = new ResultadoCompetenciaId();

    @Column(name = "puntajeObtenido", nullable = false)
    private Double puntajeObtenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCuestionario")
    @JoinColumn(name = "idCuestionario")
    private Cuestionario cuestionario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCompetencia")
    @JoinColumn(name = "idCompetencia")
    private Competencia competencia;
}
