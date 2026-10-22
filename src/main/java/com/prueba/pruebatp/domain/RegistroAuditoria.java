package com.prueba.pruebatp.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "REGISTRO_AUDITORIA")
public class RegistroAuditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRegistro")
    private Integer idRegistro;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "hora", nullable = false)
    private LocalTime hora;

    @Column(name = "accion", nullable = false)
    private String accion;

    @Column(name = "entidadAfectada", nullable = false)
    private String entidadAfectada;

    @Column(name = "idEntidadAfectada")
    private Integer idEntidadAfectada;

    //usuario que realizó la accion
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = true)
    private Usuario usuario;
}
