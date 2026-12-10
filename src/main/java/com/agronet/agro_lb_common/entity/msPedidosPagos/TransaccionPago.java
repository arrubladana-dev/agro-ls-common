package com.agronet.agro_lb_common.entity.msPedidosPagos;

import java.time.LocalDateTime;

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
@Table(name = "transccion_pago")
public class TransaccionPago {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private Integer fkIdPedido;

    @NotBlank
    private String idTransaccionPasarela;

    @NotNull
    private LocalDateTime fechaPago;

    @NotBlank
    private String estadoPago;
}