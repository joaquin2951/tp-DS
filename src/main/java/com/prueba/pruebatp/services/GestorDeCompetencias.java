package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.ICompetenciaDAO;
import com.prueba.pruebatp.domain.Competencia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestorDeCompetencias {

    private final ICompetenciaDAO competenciaDAO;

    @Autowired
    public GestorDeCompetencias(ICompetenciaDAO competenciaDAO) {
        this.competenciaDAO = competenciaDAO;
    }

    /** Búsqueda "contiene"; nombre "" devuelve todas. */
    @Transactional(readOnly = true)
    public List<Competencia> buscarCompetencias(String nombre) {
        return competenciaDAO.buscarPorNombre(nombre);
    }
}
