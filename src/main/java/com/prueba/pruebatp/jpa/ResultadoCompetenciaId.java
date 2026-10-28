package com.prueba.pruebatp.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class ResultadoCompetenciaId implements Serializable {
    private int idCuestionario;
    private int idCompetencia;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResultadoCompetenciaId that = (ResultadoCompetenciaId) o;
        return idCuestionario == that.idCuestionario && idCompetencia == that.idCompetencia;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCuestionario, idCompetencia);
    }
}
