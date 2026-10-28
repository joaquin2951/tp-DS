package com.prueba.pruebatp.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "EVALUACION")
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEvaluacion")
    private int idEvaluacion;

    @Column(name = "nroEvaluacion", nullable = false, unique = true)
    private int nroEvaluacion;

    @Column(name = "fechaCreacion", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "horaCreacion", nullable = false)
    private LocalTime horaCreacion;


    @OneToMany(mappedBy = "evaluacion", cascade = CascadeType.ALL, orphanRemoval = true ,fetch = FetchType.LAZY)
    private List<Cuestionario> cuestionarios = new ArrayList<Cuestionario>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPuesto",nullable = false)
    private Puesto puesto;


}
