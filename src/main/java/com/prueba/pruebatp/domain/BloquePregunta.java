package com.prueba.pruebatp.domain;

/*
* clase asociativa entre BloqueCuestionario y Pregunta (M:N)
* representa relacion CONTIENE_PREGUNTA en el DER
* Incluye el orden de la pregunta dentro del bloque y
* la respuesta del candidato (puede ser null si aun no respondio).
*
* */

public class BloquePregunta {
    private int idBloquePregunta;
    private int orden;


    //un BloquePregunta conoce a un BloqueCuestionario
    private BloqueCuestionario bloqueCuestionario;

    //un BloquePregunta conoce a una Pregunta
    private Pregunta pregunta;

    // La respuesta del candidato para esta pregunta en este bloque
    // Es null hasta que el candidato responda
    private RespuestaCandidato respuesta;
}
