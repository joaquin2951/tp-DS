package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.Usuario;

import java.util.Optional;

public class UsuarioDAOImplH2 implements IUsuarioDAO{

    @Override
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
    return null;
    }

    @Override
    public Optional<Usuario> buscarPorDocumento(String tipoDoc, String nroDoc) {
    return null;
    }
}
