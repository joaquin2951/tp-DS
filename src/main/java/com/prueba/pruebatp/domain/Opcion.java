package com.prueba.pruebatp.domain;

public class Opcion {
    private int idOpcion;
    private String nombre;
    private String descripcion;
    private boolean estaActiva;
    private double ponderacion;
    //private int ordenDeVisualizacion; //fijarse si es util

    //Varias Opciones son parte de UNA Pregunta
    private Pregunta pregunta;


}
