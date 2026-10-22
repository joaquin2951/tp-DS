package com.prueba.pruebatp.domain;

import java.util.List;

public class Pregunta {
    private int idPregunta;
    private String nombre;
    private String descripcion;
    private boolean estaActiva;

    //Muchas preguntas son parte de UN factor
    private Factor factor;

    //Una pregunta puede tener varias OPCIONES de respuesta
    private List<Opcion> opciones;


}
