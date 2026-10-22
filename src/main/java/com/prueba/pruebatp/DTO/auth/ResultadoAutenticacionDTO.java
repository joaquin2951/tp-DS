package com.prueba.pruebatp.DTO.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultadoAutenticacionDTO {
    //para consultor
    String nombreUsuario;
    String contrasenia;

    //para candidato
    String tipoDocumento;
    String nroDocumento;
    String claveAcceso;

    //para ambos
    String nombre;
    String apellido;
    String email;
    String legajo;//puede ser legajoCandidato o legajoConsultor
}
