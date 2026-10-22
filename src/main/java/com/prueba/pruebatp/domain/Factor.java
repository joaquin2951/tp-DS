package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.jpa.FactorId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Data
@Table(name = "FACTOR")
public class Factor {
    @EmbeddedId
    private FactorId id = new FactorId();

    @Column(name = "codigo", nullable = false, unique = true)
    private int codigo;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "estaActivo", nullable = false)
    private boolean estaActivo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("idCompetencia")
    @JoinColumn(name = "idCompetencia", nullable = false)
    private Competencia competencia;

    @OneToMany(mappedBy = "factor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Pregunta> preguntas = new ArrayList<Pregunta>();

    public int getNroOrden() {
        return id != null ? id.getNroOrden() : null;
    }

    public void setNroOrden(int nroOrden) {
        if (this.id == null)
            this.id = new FactorId();
        this.id.setNroOrden(nroOrden);
    }

}
