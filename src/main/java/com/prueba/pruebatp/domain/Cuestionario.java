package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.enums.EstadoCuestionario;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Cuestionario {
    private int idCuestionario;
    private String claveAcceso;
    private EstadoCuestionario estado;
    private LocalDate fechaCreacion;
    private LocalTime horaCreacion;
    private LocalDate fechaFinalizacion;
    private LocalTime horaFinalizacion;
    private int cantidadAccesos;
    private int accesosPermitidos;
    private int tiempoMaximo; //está en minutos


    //un cuestionario pertenece a una evaluacion
    private Evaluacion evaluacion;

    //un cuestionario tiene varios bloques
    private List<BloqueCuestionario> bloques;

    //un cuestionario tiene varios resultados...
    private List<ResultadoFactor> resultadosFactor;

    private List<ResultadoCompetencia> resultadosCompetencia;

    //un cuestionario tiene varias respuestas
    private List<RespuestaCandidato> respuestas;//NO VA, ACTUALIZADO POR BLOQUEPREGUNTA

    //muchos cuestionarios pueden ser realizados por UN MISMO CANDIDATO
    private Candidato candidato;



}
