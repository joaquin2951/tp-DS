package com.prueba.pruebatp.services;

import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Simula el directorio LDAP externo de la organización. Las credenciales del consultor se validan acá
 * y no en la base de datos. En la versión real se reemplaza por una consulta al servidor LDAP.
 */
@Service
public class GestorLDAP {

    // usuario -> contraseña (simulación)
    private static final Map<String, String> DIRECTORIO = Map.of("ADMIN", "123",
        "MGARCIA", "123",
        "RPEREZ", "123");

    public Boolean validarCredenciales(String usuario, String contrasenia) {
        if (usuario == null || contrasenia == null) return false;
        return contrasenia.equals(DIRECTORIO.get(usuario));
    }
}
