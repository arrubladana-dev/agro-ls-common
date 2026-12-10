package com.agronet.agro_lb_common.entity.msTranporte;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msTransporte.RespuestaAsignacion;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "Asignacion_Transportador")
public class AsignacionTransportador {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idAsignacion;

    @NotNull
    @Column(name = "id_solicitud")          
    private Long idSolicitud;

    @NotNull
    @Column(name = "id_usuario_transportador") 
    private Long idUsuarioTransportador;

    @NotNull
    @Column(name = "respuesta")
    private RespuestaAsignacion respuesta;

    @Size(max = 255)
    @Column(name = "motivo_rechazo")
    private String motivoRechazo;

    @CreationTimestamp
    @Column(name = "fecha_asignacion")
    private LocalDateTime fechaAsignacion;

    @Column(name = "fecha_respuesta")
    private LocalDateTime fechaRespuesta;
}
