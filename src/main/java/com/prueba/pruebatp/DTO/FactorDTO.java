package com.prueba.pruebatp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FactorDTO {
    private int codigo;
    private String nombre;
    private String descripcion;
    private String nombreCompetencia;
    private int codigoCompetencia;
    private int nroOrden;
}
