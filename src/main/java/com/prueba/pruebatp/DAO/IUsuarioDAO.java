package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.Usuario;

import java.util.Optional;

public interface IUsuarioDAO {
    // Usado en autenticación del consultor
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario);
    // Usado en autenticación del candidato
    public Optional<Usuario> buscarPorDocumento(String tipoDoc, String nroDoc);
}
