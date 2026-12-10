package com.agronet.agro_lb_common.entity.msAdministracion;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msAdministracion.EstadoIncidencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "seguimiento_Incidencia")
public class SeguimientoIncidencia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seguimiento")
    private Long idSeguimiento;

    @NotNull
    @Column(name = "id_incidencia")          
    private Long idIncidencia;

    @NotNull
    @Column(name = "id_usuario_autor")       
    private Long idUsuarioAutor;

    @NotBlank
    @Column(name = "comentario")
    private String comentario;

    @NotNull
    @Column(name = "estado_nuevo")                            
    private EstadoIncidencia estadoNuevo;

    @CreationTimestamp
    @Column(name = "fecha", updatable = false)
    private LocalDateTime fecha;
}
