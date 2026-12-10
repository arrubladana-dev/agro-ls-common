package com.agronet.agro_lb_common.entity.msTranporte;

import java.time.LocalDateTime;

import com.agronet.agro_lb_common.enums.msTransporte.TipoParada;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Entity
@Table(name = "Parada_Ruta")
public class ParadaRuta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parada")
    private Long idParada;

    @NotNull
    @Column(name = "id_ruta", nullable = false)                // FK interna
    private Long idRuta;

    @NotNull
    @Column(name = "id_solicitud", nullable = false)           // FK interna
    private Long idSolicitud;

    @NotNull
    @Column(name = "tipo_parada", nullable = false)
    private TipoParada tipoParada;

    @NotNull
    @Positive
    @Column(name = "orden_parada", nullable = false)
    private Integer ordenParada;

    @Column(name = "hora_estimada_llegada")
    private LocalDateTime horaEstimadaLlegada;

    @Column(name = "hora_real_llegada")
    private LocalDateTime horaRealLlegada;
}
