package com.agronet.agro_lb_common.entity.msAdministracion;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msAdministracion.EstadoIncidencia;
import com.agronet.agro_lb_common.enums.msAdministracion.Prioridad;
import com.agronet.agro_lb_common.enums.msAdministracion.TipoIncidencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "Incidencia")
public class Incidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_incidencia")
    private Long idIncidencia;

    @NotNull
    @Column(name = "id_usuario_reporta")   
    private Long idUsuarioReporta;

    @NotNull
    @Column(name = "tipo_incidencia")
    private TipoIncidencia tipoIncidencia;

    @Column(name = "id_referencia")                          
    private Long idReferencia;

    @NotBlank
    @Size(max = 255)
    @Column(name = "titulo", nullable = false)
    private String titulo;

    @NotBlank
    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @NotNull
    @Column(name = "prioridad", nullable = false)
    private Prioridad prioridad;

    @NotNull
    @Column(name = "estado", nullable = false)
    private EstadoIncidencia estado;

    @Column(name = "id_usuario_admin_asignado")               
    private Long idUsuarioAdminAsignado;

    @Column(name = "solucion")
    private String solucion;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_resolucion")
    private LocalDateTime fechaResolucion;
}
