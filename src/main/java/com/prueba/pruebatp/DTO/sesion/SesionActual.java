package com.prueba.pruebatp.DTO.sesion;

import com.prueba.pruebatp.DTO.CandidatoDTO;
import com.prueba.pruebatp.DTO.UsuarioDTO;
import org.springframework.stereotype.Component;

/**
 * Quién está usando la aplicación de escritorio. Es un recurso de la implementación (no está en el diagrama):
 * las pantallas leen de acá el idUsuario / legajo y lo pasan como parámetro a los gestores.
 */
@Component
public class SesionActual {
    private UsuarioDTO usuarioLogueado;
    private CandidatoDTO candidatoLogueado;

    public UsuarioDTO getUsuarioLogueado() { return usuarioLogueado; }

    public void setUsuarioLogueado(UsuarioDTO usuario) { this.usuarioLogueado = usuario; }

    public CandidatoDTO getCandidatoLogueado() { return candidatoLogueado; }

    public void setCandidatoLogueado(CandidatoDTO candidato) { this.candidatoLogueado = candidato; }

    public void cerrarSesion() {
        this.usuarioLogueado = null;
        this.candidatoLogueado = null;
    }
}
