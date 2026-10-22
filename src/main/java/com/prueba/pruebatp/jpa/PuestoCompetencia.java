package com.prueba.pruebatp.jpa;

import com.prueba.pruebatp.domain.Competencia;
import com.prueba.pruebatp.domain.Puesto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*clase asociativa de Puesto y Competencia*/

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "PUESTO_COMPETENCIA")
public class PuestoCompetencia {
    @EmbeddedId
    private PuestoCompetenciaId id = new PuestoCompetenciaId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idPuesto")
    @JoinColumn(name = "idPuesto")
    private Puesto puesto;


    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCompetencia")
    @JoinColumn(name = "idCompetencia")
    private Competencia competencia;

    @Column(name = "ponderacion",nullable = false)
    private Double ponderacion;


}
