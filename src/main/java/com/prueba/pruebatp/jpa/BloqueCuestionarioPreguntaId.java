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
public class BloqueCuestionarioPreguntaId implements Serializable {
    private int idBloqueCuestionario;
    private int idPregunta;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BloqueCuestionarioPreguntaId that = (BloqueCuestionarioPreguntaId) o;
        return Objects.equals(idBloqueCuestionario, that.idBloqueCuestionario) && Objects.equals(idPregunta, that.idPregunta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idBloqueCuestionario, idPregunta);
    }
}
