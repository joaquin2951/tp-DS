package com.prueba.pruebatp.jpa;

import com.prueba.pruebatp.domain.BloqueCuestionario;
import com.prueba.pruebatp.domain.Pregunta;
import com.prueba.pruebatp.domain.RespuestaCandidato;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
* tabla intermedia de BloqueCuestionario y Pregunta
* */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "BLOQUE_CUESTIONARIO_PREGUNTA")
public class BloqueCuestionarioPregunta {
    @EmbeddedId
    private BloqueCuestionarioPreguntaId idBloqueCuestionario = new BloqueCuestionarioPreguntaId();

    @Column(name = "orden", nullable = false)
    private int orden;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idBloqueCuestionario")
    @JoinColumn(name = "idBloqueCuestionario")
    private BloqueCuestionario bloqueCuestionario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idPregunta")
    @JoinColumn(name = "idPregunta")
    private Pregunta pregunta;

    // La respuesta del candidato para esta pregunta en este bloque
    // Es null hasta que el candidato responda
    @OneToOne(mappedBy = "bloqueCuestionarioPregunta", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private RespuestaCandidato respuestaCandidato;
}
