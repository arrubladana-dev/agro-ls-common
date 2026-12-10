package com.agronet.agro_lb_common.entity.msTranporte;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "disponibilidad_Transportador")
public class DisponibilidadTransportador {
    
    @Id                                                        // el id es el del usuario, no es autoincremental
    @Column(name = "id_usuario_transportador")                 // referencia lógica -> Usuarios
    private Long idUsuarioTransportador;

    @Column(name = "disponible", nullable = false)
    private Boolean disponible = true;

    @Column(name = "latitud_actual", nullable = false)
    private BigDecimal latitudActual;

    @Column(name = "longitud_actual", nullable = false)
    private BigDecimal longitudActual;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}
