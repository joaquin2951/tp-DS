package com.prueba.pruebatp.DTO.sesion;

import com.prueba.pruebatp.DTO.auth.ResultadoAutenticacionDTO;
import org.springframework.stereotype.Component;

@Component
public class SesionActual {
    private ResultadoAutenticacionDTO usuarioLogueado;

    public ResultadoAutenticacionDTO getUsuarioLogueado() {
        return usuarioLogueado;
    }
    public void setUsuarioLogueado(ResultadoAutenticacionDTO dto) {
        this.usuarioLogueado = dto;
    }
}
