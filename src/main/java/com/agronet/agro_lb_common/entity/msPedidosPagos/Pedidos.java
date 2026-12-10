package com.agronet.agro_lb_common.entity.msPedidosPagos;

import java.time.LocalDateTime;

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
@Table(name = "pedidos")
public class Pedidos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "id_comprador")
    private Long idComprador;

    @NotBlank
    @Column(name = "estado_pedido")
    private String estadoPedido;

    @NotNull
    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;
}
