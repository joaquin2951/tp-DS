package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.IPuestoDAO;
import com.prueba.pruebatp.domain.Puesto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestorDePuestos {

    private final IPuestoDAO puestoDAO;

    @Autowired
    public GestorDePuestos(IPuestoDAO puestoDAO) {
        this.puestoDAO = puestoDAO;
    }

    @Transactional(readOnly = true)
    public Puesto buscarPuestoPorCodigo(int codigoPuesto) {
        return puestoDAO.buscarPorCodigo(codigoPuesto)
                .orElseThrow(() -> new IllegalArgumentException("No existe el puesto " + codigoPuesto));
    }

    /** Búsqueda "contiene"; los filtros vacíos ("") no filtran. */
    @Transactional(readOnly = true)
    public List<Puesto> buscarPuestos(String codigo, String nombre, String empresa) {
        return puestoDAO.buscarPorFiltros(codigo, nombre, empresa);
    }
}
