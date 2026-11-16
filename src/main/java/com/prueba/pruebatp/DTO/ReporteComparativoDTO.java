package com.prueba.pruebatp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReporteComparativoDTO {
    private LocalDate emitidoFecha;
    private LocalTime emitidoHora;
    private String nombreFuncion;
    private String nombreEmpresa;
    private String nombreUsuarioEmision;
    private String dniUsuarioEmision;
    private String nombreCandidato;
    private String dniCandidato;
    /** true si el candidato alcanza el puntaje requerido en todas las competencias de la función. */
    private boolean aprobado;
    private List<FilaComparativaDTO> filasCompetencias = new ArrayList<>();
}
