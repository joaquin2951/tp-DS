package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.enums.EstadoCuestionario;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "CUESTIONARIO")
public class Cuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCuestionario")
    private int idCuestionario;

    @Column(name = "claveAcceso", unique = true, nullable = false)
    private String claveAcceso;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoCuestionario estado;

    @Column(name = "fechaCreacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "horaCreacion", nullable = false)
    private LocalTime horaCreacion;

    @Column(name = "fechaFinalizacion")
    private LocalDate fechaFinalizacion;

    @Column(name = "horaFinalizacion")
    private LocalTime horaFinalizacion;

    @Column(name = "cantidadAccesos", nullable = false)
    private int cantidadAccesos;

    @Column(name = "accesosPermitidos", nullable = false)
    private int accesosPermitidos;

    @Column(name = "tiempoMaximo", nullable = false)
    private int tiempoMaximo; //está en minutos


    //un cuestionario pertenece a una evaluacion
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEvaluacion",nullable = false)
    private Evaluacion evaluacion;

    //un cuestionario tiene varios bloques
    @OneToMany(mappedBy = "cuestionario", cascade = CascadeType.ALL, orphanRemoval = true ,fetch = FetchType.LAZY)
    private List<BloqueCuestionario> bloques = new ArrayList<>();


    //un cuestionario tiene varios resultados...
    @OneToMany(mappedBy = "cuestionario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ResultadoFactor> resultadosFactor = new ArrayList<>();

    @OneToMany(mappedBy = "cuestionario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ResultadoCompetencia> resultadosCompetencia = new ArrayList<>();

    /*
    //un cuestionario tiene varias respuestas
    private List<RespuestaCandidato> respuestas = new ArrayList<>();//NO VA, ACTUALIZADO POR BLOQUEPREGUNTA
    */


    //muchos cuestionarios pueden ser realizados por UN MISMO CANDIDATO
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRol", nullable = false)
    private Candidato candidato;



}
