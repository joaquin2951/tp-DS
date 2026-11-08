package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.ICandidatoDAO;
import com.prueba.pruebatp.domain.Candidato;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestorDeCandidatos {

    private final ICandidatoDAO candidatoDAO;

    @Autowired
    public GestorDeCandidatos(ICandidatoDAO candidatoDAO) {
        this.candidatoDAO = candidatoDAO;
    }

    @Transactional(readOnly = true)
    public Candidato obtenerCandidato(int legajo) {
        return candidatoDAO.buscarPorLegajo(legajo)
                .orElseThrow(() -> new IllegalArgumentException("No existe el candidato " + legajo));
    }

    /** Búsqueda "contiene"; los filtros vacíos ("") no filtran. */
    @Transactional(readOnly = true)
    public List<Candidato> buscarCandidatos(String nombre, String apellido, String nroCandidato) {
        return candidatoDAO.buscarPorFiltros(nombre, apellido, nroCandidato);
    }
}
