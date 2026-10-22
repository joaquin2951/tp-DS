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
public class FactorId implements Serializable {
    private int idCompetencia;
    private int nroOrden;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FactorId factorId = (FactorId) o;
        return Objects.equals(idCompetencia, factorId.idCompetencia) &&
                Objects.equals(nroOrden, factorId.nroOrden);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCompetencia, nroOrden);
    }
}
