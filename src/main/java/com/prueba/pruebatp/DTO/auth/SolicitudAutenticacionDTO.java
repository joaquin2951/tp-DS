package com.prueba.pruebatp.DTO.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudAutenticacionDTO {
    //para consultor
    String nombreUsuario;
    String contrasenia;
    //para candidato
    String tipoDocumento;
    String nroDocumento;
    String claveAcceso;
}
