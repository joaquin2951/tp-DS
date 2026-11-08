package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.IFactorDAO;
import com.prueba.pruebatp.domain.Factor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestorDeFactores {

    private final IFactorDAO factorDAO;

    @Autowired
    public GestorDeFactores(IFactorDAO factorDAO) {
        this.factorDAO = factorDAO;
    }

    @Transactional(readOnly = true)
    public Factor obtenerFactor(int codigoFactor) {
        return factorDAO.buscarPorCodigo(codigoFactor)
                .orElseThrow(() -> new IllegalArgumentException("No existe el factor " + codigoFactor));
    }

    @Transactional(readOnly = true)
    public List<Factor> buscarFactoresPorCompetencia(int codigoCompetencia) {
        return factorDAO.buscarPorCompetencia(codigoCompetencia);
    }

    @Transactional(readOnly = true)
    public List<Factor> buscarFactores(String nombreCompetencia, String nombreFactor) {
        return factorDAO.buscarPorFiltros(nombreCompetencia, nombreFactor);
    }
}
