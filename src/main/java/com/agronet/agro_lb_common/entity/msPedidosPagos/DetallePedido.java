package com.agronet.agro_lb_common.entity.msPedidosPagos;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Entity
@Table(name = "calificaciones")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column (name = "fk_id_pedido")
    private Integer fkIdPedido;

    @NotNull
    @Column (name = "fk_id_producto")
    private Integer idProducto;

    @NotNull
    @Positive
    @Column (name = "cantidad")
    private Integer cantidad;

    @NotNull
    @PositiveOrZero
    @Column (name = "precio_unitario")
    private BigDecimal precioUnitario;
}