package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IPreguntaDAO extends JpaRepository<Pregunta, Integer> {

    default void guardar(Pregunta pregunta) { save(pregunta); }

    default void modificar(Pregunta pregunta) { save(pregunta); }

    default void eliminar(int idPregunta) { deleteById(idPregunta); }

    // consultas derivadas de Spring Data (no distinguen mayúsculas)
    boolean existsByNombreIgnoreCaseAndFactorCodigo(String nombre, int codigoFactor);

    boolean existsByPreguntaIgnoreCaseAndFactorCodigo(String pregunta, int codigoFactor);

    default boolean existePorNombreEnFactor(String nombre, int codigoFactor) {
        return existsByNombreIgnoreCaseAndFactorCodigo(nombre, codigoFactor);
    }

    default boolean existePorPreguntaEnFactor(String pregunta, int codigoFactor) {
        return existsByPreguntaIgnoreCaseAndFactorCodigo(pregunta, codigoFactor);
    }

    // codigoCompetencia y codigoFactor pueden ser null (no filtran); nombre "" no filtra.
    @Query("""
            SELECT p FROM Pregunta p
            WHERE (CAST(:codigoCompetencia AS integer) IS NULL OR p.factor.competencia.codigo = :codigoCompetencia)
              AND (CAST(:codigoFactor AS integer) IS NULL OR p.factor.codigo = :codigoFactor)
              AND LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
            ORDER BY p.factor.competencia.nombre, p.factor.nroOrden, p.nombre
            """)
    List<Pregunta> buscarPorFiltros(@Param("codigoCompetencia") Integer codigoCompetencia,
                                    @Param("codigoFactor") Integer codigoFactor,
                                    @Param("nombre") String nombre);

    // Solo preguntas activas: son las que pueden entrar en un cuestionario
    @Query("SELECT p FROM Pregunta p WHERE p.factor.codigo = :codigoFactor AND p.estaActiva = true ORDER BY p.idPregunta")
    List<Pregunta> buscarPorFactor(@Param("codigoFactor") int codigoFactor);
}
