package com.agronet.agro_lb_common.entity.msTranporte;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msTransporte.EstadoEnvio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "historial_Envio")
public class HistorialEnvio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "id_solicitud")          
    private Long idSolicitud;

    @Column(name = "estado_anterior")
    private EstadoEnvio estadoAnterior;

    @NotNull
    @Column(name = "estado_nuevo")
    private EstadoEnvio estadoNuevo;

    @Column(name = "id_usuario_cambio")                        // referencia lógica, null si lo hizo el sistema
    private Long idUsuarioCambio;

    @CreationTimestamp
    @Column(name = "fecha_cambio")
    private LocalDateTime fechaCambio;
}
