package com.prueba.pruebatp.DAO;

import com.prueba.pruebatp.domain.Puesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IPuestoDAO extends JpaRepository<Puesto, Integer> {

    default void guardar(Puesto puesto) { save(puesto); }

    default void modificar(Puesto puesto) { save(puesto); }

    default void eliminar(int codigo) { buscarPorCodigo(codigo).ifPresent(this::delete); }

    @Query("SELECT p FROM Puesto p WHERE p.codigo = :codigo")
    Optional<Puesto> buscarPorCodigo(@Param("codigo") int codigo);

    // Los filtros vacíos ("") no filtran. Los textos se buscan por coincidencia parcial, sin distinguir mayúsculas.
    @Query("""
            SELECT p FROM Puesto p
            WHERE (:codigo = '' OR CAST(p.codigo AS string) LIKE CONCAT('%', :codigo, '%'))
              AND LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
              AND LOWER(p.nombreEmpresa) LIKE LOWER(CONCAT('%', :empresa, '%'))
            ORDER BY p.nombre
            """)
    List<Puesto> buscarPorFiltros(@Param("codigo") String codigo,
                                  @Param("nombre") String nombre,
                                  @Param("empresa") String empresa);
}
