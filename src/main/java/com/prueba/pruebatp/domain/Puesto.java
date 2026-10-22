package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.jpa.PuestoCompetencia;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "PUESTO")
public class Puesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPuesto")
    private int idPuesto;

    @Column(name = "codigo", nullable = false, unique = true)
    private int codigo;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "nombreEmpresa", nullable = false)
    private String nombreEmpresa;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "estaActivo",nullable = false)
    private boolean estaActivo;

    @OneToMany(mappedBy = "puesto", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PuestoCompetencia> competenciasRequeridas = new ArrayList<PuestoCompetencia>();


    @OneToMany(mappedBy = "puesto", fetch = FetchType.LAZY)
    private List<Evaluacion> evaluaciones = new ArrayList<Evaluacion>();


}
