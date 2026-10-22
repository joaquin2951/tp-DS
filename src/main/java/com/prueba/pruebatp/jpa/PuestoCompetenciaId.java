package com.prueba.pruebatp.jpa;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable
public class PuestoCompetenciaId implements Serializable {
    private int idPuesto;
    private int idCompetencia;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PuestoCompetenciaId that = (PuestoCompetenciaId) o;
        return Objects.equals(idPuesto, that.idPuesto) && Objects.equals(idCompetencia, that.idCompetencia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPuesto, idCompetencia);
    }

}
