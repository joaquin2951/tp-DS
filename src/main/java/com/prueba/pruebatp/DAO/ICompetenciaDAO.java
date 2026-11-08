package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ICompetenciaDAO extends JpaRepository<Competencia, Integer> {

    default void guardar(Competencia competencia) { save(competencia); }

    default void modificar(Competencia competencia) { save(competencia); }

    default void eliminar(int codigo) { buscarPorCodigo(codigo).ifPresent(this::delete); }

    @Query("SELECT c FROM Competencia c WHERE c.codigo = :codigo")
    Optional<Competencia> buscarPorCodigo(@Param("codigo") int codigo);

    // nombre "" devuelve todas
    @Query("SELECT c FROM Competencia c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')) ORDER BY c.nombre")
    List<Competencia> buscarPorNombre(@Param("nombre") String nombre);
}
