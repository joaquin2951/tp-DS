package com.prueba.pruebatp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Una competencia del reporte comparativo: lo requerido por la función vs lo obtenido por el candidato. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilaComparativaDTO {
    private String nombreCompetencia;
    private double puntajeRequerido;
    private double puntajeObtenido;

    public boolean isCumple() {
        return puntajeObtenido >= puntajeRequerido;
    }
}
