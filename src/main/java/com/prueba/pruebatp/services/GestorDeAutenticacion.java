package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DTO.auth.ResultadoAutenticacionDTO;
import com.prueba.pruebatp.DTO.auth.SolicitudAutenticacionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GestorDeAutenticacion {
    @Autowired
    private GestorLDAP gestorLDAP;

    public ResultadoAutenticacionDTO autenticarConsultor(SolicitudAutenticacionDTO solicitudAutenticacionDTO) throws IllegalArgumentException{
        boolean valido = gestorLDAP.validarCredenciales(solicitudAutenticacionDTO);
        if(!valido){
            throw new IllegalArgumentException("usuario o contraseña invalidos");
        }

        ResultadoAutenticacionDTO resultadoAutenticacionDTO = new ResultadoAutenticacionDTO();
        resultadoAutenticacionDTO.setNombreUsuario(solicitudAutenticacionDTO.getNombreUsuario());
       return resultadoAutenticacionDTO;
    }


    public ResultadoAutenticacionDTO autenticarCandidato(SolicitudAutenticacionDTO solicitudAutenticacionDTO){

        ResultadoAutenticacionDTO resultadoAutenticacionDTO = new ResultadoAutenticacionDTO();
        resultadoAutenticacionDTO.setNombreUsuario(solicitudAutenticacionDTO.getNombreUsuario());
        return resultadoAutenticacionDTO;
    }
}
