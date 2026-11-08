package com.prueba.pruebatp.services;

import com.prueba.pruebatp.DAO.IOpcionDeRespuestaDAO;
import com.prueba.pruebatp.domain.OpcionDeRespuesta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestorOpcionesDeRespuestas {

    private final IOpcionDeRespuestaDAO opcionDeRespuestaDAO;

    @Autowired
    public GestorOpcionesDeRespuestas(IOpcionDeRespuestaDAO opcionDeRespuestaDAO) {
        this.opcionDeRespuestaDAO = opcionDeRespuestaDAO;
    }

    /** Búsqueda "contiene"; nombre "" devuelve todas. */
    @Transactional(readOnly = true)
    public List<OpcionDeRespuesta> buscarOpciones(String nombre) {
        return opcionDeRespuestaDAO.buscarPorNombre(nombre);
    }

    @Transactional(readOnly = true)
    public OpcionDeRespuesta obtenerOpcionDeRespuesta(int idOpcionDeRespuesta) {
        return opcionDeRespuestaDAO.buscarPorId(idOpcionDeRespuesta)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la opción de respuesta " + idOpcionDeRespuesta));
    }
}
