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
public class OpcionId implements Serializable {
    private int idOpcion;
    private int idPregunta;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OpcionId opcionId = (OpcionId) o;
        return Objects.equals(idPregunta, opcionId.idPregunta) &&
                Objects.equals(idOpcion, opcionId.idOpcion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOpcion, idPregunta);
    }
}
