package com.prueba.pruebatp.domain;


import java.util.List;

public class BloqueCuestionario {
    private int numeroBloque; //partial-key
    private int cantidadPreguntas; //derivado
    private boolean estaCompleto;

    //Muchos bloqueCuestionario pertenecen a UN cuestionario
    private Cuestionario cuestionario;

    //Muchos BloqueCuestionario pueden tener VARIAS Pregunta (M:N)
    //Por lo tanto, un BloqueCuestionario puede tener varios BloquePregunta
    //cada BloquePregunta ve UN BloqueCuestionario y UNA Pregunta
    private List<BloquePregunta> preguntas;



    //public boolean validarBloqueRespondido(){}
}
