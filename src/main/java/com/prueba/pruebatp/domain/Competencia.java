package com.prueba.pruebatp.domain;

import com.prueba.pruebatp.enums.TipoCompetencia;
import com.prueba.pruebatp.jpa.PuestoCompetencia;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "COMPETENCIA")
public class Competencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCompetencia")
    private int idCompetencia;
    @Column(name = "codigo", nullable = false, unique = true)
    private int codigo;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "estaActivo", nullable = false)
    private boolean estaActivo;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoCompetencia tipo;

    @OneToMany(mappedBy = "competencia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PuestoCompetencia> puestos = new ArrayList<PuestoCompetencia>();

    @OneToMany(mappedBy = "competencia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Factor> factores = new ArrayList<>();

    //para sincronizar ambos lados de nuestra relacion
    public void agregarFactor(Factor factor) {
        factores.add(factor);
        factor.setCompetencia(this);
    }

    public void removerFactor(Factor factor) {
        factores.remove(factor);
        factor.setCompetencia(null);
    }
}
