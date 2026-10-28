package com.prueba.pruebatp.domain;


import com.prueba.pruebatp.jpa.BloqueCuestionarioPregunta;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "BLOQUE_CUESTIONARIO")
public class BloqueCuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idBloqueCuestionario;

    @Column(name = "numeroBloque", nullable = false)
    private int numeroBloque; //partial-key

    //private int cantidadPreguntas; //derivado

    @Column(name = "estaCompleto", nullable = false)
    private boolean estaCompleto;

    //Muchos bloqueCuestionario pertenecen a UN cuestionario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCuestionario", nullable = false)
    private Cuestionario cuestionario;

    //Muchos BloqueCuestionario pueden tener VARIAS Pregunta (M:N)
    //Por lo tanto, un BloqueCuestionario puede tener varios BloqueCuestionarioPregunta
    //cada BloqueCuestionarioPregunta ve UN BloqueCuestionario y UNA Pregunta
    @OneToMany(mappedBy = "bloqueCuestionario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BloqueCuestionarioPregunta> preguntas;


    //Atributo derivado
    @Transient
    public int getCantidadPreguntas() {
        return preguntas != null ? preguntas.size() : 0;
    }

    //public boolean validarBloqueRespondido(){}
}
