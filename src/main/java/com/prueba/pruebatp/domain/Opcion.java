package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.jpa.OpcionId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "OPCION")
public class Opcion {
    @EmbeddedId
    private OpcionId id = new OpcionId();;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @Column(name = "estaActiva", nullable = false)
    private boolean estaActiva;

    @Column(name = "ponderacion")
    private double ponderacion;

    //Varias Opciones son parte de UNA Pregunta
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idPregunta")
    @JoinColumn(name = "idPregunta",nullable = false)
    private Pregunta pregunta;


    //private int ordenDeVisualizacion; //fijarse si es util
    //otra forma: el orden de visualizacion puede ser por idOpcion




}
