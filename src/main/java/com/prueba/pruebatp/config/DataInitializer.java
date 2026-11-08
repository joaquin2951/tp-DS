package com.prueba.pruebatp.config;

import com.prueba.pruebatp.DAO.IUsuarioDAO;
import com.prueba.pruebatp.domain.Candidato;
import com.prueba.pruebatp.domain.Consultor;
import com.prueba.pruebatp.domain.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Component
@Order(1)
@ConditionalOnProperty(
        name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataInitializer implements CommandLineRunner {

    private final IUsuarioDAO usuarioDAO;

    @Autowired
    public DataInitializer(IUsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public void run(String... args) {
        sembrarConsultor("ADMIN", "Administrador", "Capital Humano", "DNI", "30000001", 1);
        sembrarSistema();
        sembrarCandidato("Juan", "Pérez", "20111222", 'M', 1001);
        sembrarCandidato("María", "Gómez", "27333444", 'F', 1002);
        sembrarCandidato("Lucas", "Fernández", "34555666", 'M', 1003);
        sembrarCandidato("Sofía", "Rodríguez", "38777888", 'F', 1004);
        sembrarCandidato("Martín", "López", "40999000", 'M', 1005);
    }

    private void sembrarConsultor(String nombreUsuario, String nombre, String apellido,
                                  String tipoDoc, String nroDoc, int legajo) {
        if (usuarioDAO.buscarPorNombreUsuario(nombreUsuario).isPresent()) return;

        Usuario u = nuevoUsuario(nombreUsuario, nombre, apellido, tipoDoc, nroDoc, 'M');
        Consultor c = new Consultor();
        c.setLegajoConsultor(legajo);
        c.setFechaAsignacion(LocalDate.now());
        c.setEstaActivo(true);
        c.setUsuario(u);
        u.getRoles().add(c);
        usuarioDAO.save(u);
    }

    /** Usuario técnico para registrar en auditoría las acciones del proceso batch */
    private void sembrarSistema() {
        if (usuarioDAO.buscarPorNombreUsuario("SISTEMA").isPresent()) return;
        usuarioDAO.save(nuevoUsuario("SISTEMA", "Sistema", "Automático", "SIS", "0", 'M'));
    }

    private void sembrarCandidato(String nombre, String apellido, String nroDoc, char genero, int legajo) {
        if (usuarioDAO.buscarPorDocumento("DNI", nroDoc).isPresent()) return;

        Usuario u = nuevoUsuario(null, nombre, apellido, "DNI", nroDoc, genero);
        Candidato c = new Candidato();
        c.setLegajoCandidato(legajo);
        c.setFechaAsignacion(LocalDate.now());
        c.setEstaActivo(true);
        c.setUsuario(u);
        u.getRoles().add(c);
        usuarioDAO.save(u);
    }

    private Usuario nuevoUsuario(String nombreUsuario, String nombre, String apellido,
                                 String tipoDoc, String nroDoc, char genero) {
        Usuario u = new Usuario();
        u.setNombreUsuario(nombreUsuario);
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setTipoDocumento(tipoDoc);
        u.setNroDocumento(nroDoc);
        u.setFechaNacimiento(Date.from(LocalDate.of(1990, 1, 1).atStartOfDay(ZoneId.systemDefault()).toInstant()));
        u.setGenero(genero);
        u.setNacionalidad("Argentina");
        u.setEmail(nombreUsuario != null
                ? nombreUsuario.toLowerCase() + "@capitalhumano.local"
                : nombre.toLowerCase().replace("í", "i").replace("é", "e") + "." + nroDoc + "@demo.local");
        return u;
    }
}

