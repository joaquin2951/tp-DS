package com.prueba.pruebatp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Una función (puesto) de la grilla de CU027, con la cantidad de cuestionarios completos que tiene. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FuncionEvaluadaDTO {
    private int codigo;
    private String nombre;
    private String nombreEmpresa;
    private int cantidadCandidatosEvaluados;
}
