package com.agronet.agro_lb_common.entity.msTranporte;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
@Table(name = "tarifa_configuracion")
public class TarifaConfiguracion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @PositiveOrZero
    private BigDecimal valorBase;

    @PositiveOrZero
    private BigDecimal rescargoPeso;

    @PositiveOrZero
    private BigDecimal rescargoCantidad;

    @NotNull
    private Boolean activa;

    @NotNull
    private Long idUsuarioAdmin;

    private LocalDateTime fechasActualizacion;

}
