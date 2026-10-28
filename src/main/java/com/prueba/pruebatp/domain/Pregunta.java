package com.prueba.pruebatp.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "PREGUNTA")
public class Pregunta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPregunta")
    private int idPregunta;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @Column(name = "estaActiva", nullable = false)
    private boolean estaActiva;

    //Muchas preguntas son parte de UN factor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "nro_orden", nullable = false),
            @JoinColumn(name = "id_competencia",  nullable = false)
    })
    private Factor factor;


    //Una pregunta puede tener varias OPCIONES de respuesta
    @OneToMany(mappedBy = "pregunta", fetch = FetchType.LAZY)
    private List<Opcion> opciones = new ArrayList<>();


}
