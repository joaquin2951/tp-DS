package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DTO.auth.SolicitudAutenticacionDTO;
import org.springframework.stereotype.Service;

@Service
public class GestorLDAP {

    public boolean validarCredenciales(SolicitudAutenticacionDTO solicitudAutenticacionDTO){

        return solicitudAutenticacionDTO.getNombreUsuario().equals("ADMIN") &&
                solicitudAutenticacionDTO.getContrasenia().equals("123");
    }
}
