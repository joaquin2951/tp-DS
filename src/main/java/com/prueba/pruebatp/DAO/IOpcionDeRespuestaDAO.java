package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.OpcionDeRespuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IOpcionDeRespuestaDAO extends JpaRepository<OpcionDeRespuesta, Integer> {

    default void guardar(OpcionDeRespuesta opcionDeRespuesta) { save(opcionDeRespuesta); }

    default void modificar(OpcionDeRespuesta opcionDeRespuesta) { save(opcionDeRespuesta); }

    default void eliminar(int idOpcionDeRespuesta) { deleteById(idOpcionDeRespuesta); }

    default Optional<OpcionDeRespuesta> buscarPorId(int idOpcionDeRespuesta) { return findById(idOpcionDeRespuesta); }

    // nombre "" devuelve todas
    @Query("SELECT o FROM OpcionDeRespuesta o WHERE LOWER(o.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')) ORDER BY o.nombre")
    List<OpcionDeRespuesta> buscarPorNombre(@Param("nombre") String nombre);

    // cantidad de opciones de preguntas que usan algún ítem de este conjunto
    @Query("SELECT COUNT(o) FROM Opcion o WHERE o.itemOpcion.opcionDeRespuesta.idOpcionDeRespuesta = :id")
    long contarUsos(@Param("id") int idOpcionDeRespuesta);

    default boolean estaEnUso(int idOpcionDeRespuesta) { return contarUsos(idOpcionDeRespuesta) > 0; }
}
