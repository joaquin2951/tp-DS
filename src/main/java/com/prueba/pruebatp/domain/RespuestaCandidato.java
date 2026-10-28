package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.jpa.BloqueCuestionarioPregunta;
import com.prueba.pruebatp.jpa.BloqueCuestionarioPreguntaId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidad debil de Cuestionario.
 * Registra qué opcion eligio el candidato para una pregunta
 * dentro de un cuestionario especifico.
 */

@Data
@NoArgsConstructor
@Entity
@Table(name = "RESPUESTA_CANDIDATO")
public class RespuestaCandidato {
    @EmbeddedId
    private BloqueCuestionarioPreguntaId id;

    @Column(name = "fechaRespuesta", nullable = false)
    private LocalDate fechaRespuesta;

    @Column(name = "horaRespuesta", nullable = false)
    private LocalTime horaRespuesta;

    //Relación 1 a 1 con la tupla Bloque-Pregunta (comparte la clave primaria)
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId("id")
    @JoinColumns({
            @JoinColumn(name = "id_bloque_cuestionario", referencedColumnName = "idBloqueCuestionario"),
            @JoinColumn(name = "id_pregunta", referencedColumnName = "idPregunta")
    })
    private BloqueCuestionarioPregunta bloqueCuestionarioPregunta;

    //Relación N a 1 con la Opción elegida (que tiene clave compuesta en Opcion)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "id_opcion", referencedColumnName = "idOpcion"),
            @JoinColumn(name = "id_pregunta_opcion", referencedColumnName = "pregunta")
    })
    private Opcion opcion;

}
