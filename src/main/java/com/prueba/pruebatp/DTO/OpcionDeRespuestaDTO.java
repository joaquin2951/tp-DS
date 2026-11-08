package com.prueba.pruebatp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OpcionDeRespuestaDTO {
    private int idOpcionDeRespuesta;
    private String nombre;
    private String descripcion;
    private List<ItemOpcionDTO> items = new ArrayList<>();
}
