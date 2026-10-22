package com.prueba.pruebatp.domain;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidad debil de Cuestionario.
 * Registra qué opcion eligio el candidato para una pregunta
 * dentro de un cuestionario especifico.
 */

public class RespuestaCandidato {
    private int idRespuesta;
    private LocalDate fechaRespuesta;
    private LocalTime horaRespuesta;

    //Una RespuestaCandidato es a Un BloquePregunta
    private BloquePregunta bloquePregunta;

    //Una RespuestaCandidato es a UNA Opcion
    private Opcion opcion;
}
