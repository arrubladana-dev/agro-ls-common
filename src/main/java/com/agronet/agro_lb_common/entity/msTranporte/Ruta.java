package com.agronet.agro_lb_common.entity.msTranporte;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.agronet.agro_lb_common.enums.msTransporte.EstadoRuta;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Entity
@Table(name = "Ruta")
public class Ruta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ruta")
    private Long idRuta;

    @NotNull
    @Column(name = "id_usuario_transportador") 
    private Long idUsuarioTransportador;

    @NotNull
    @Column(name = "fecha_ruta")
    private LocalDate fechaRuta;

    @NotNull
    @Column(name = "estado_ruta")
    private EstadoRuta estadoRuta;

    @PositiveOrZero
    @Column(name = "distancia_total_km")
    private BigDecimal distanciaTotalKm;

    @PositiveOrZero
    @Column(name = "tiempo_estimado_min")
    private Integer tiempoEstimadoMin;
}
