package com.agronet.agro_lb_common.entity.msPedidosPagos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "calificaciones")
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fk_id_pedido")
    private Long fkIdPedido;

    @NotNull
    @Column(name = "id_producto")
    private Long idProducto;

    @NotNull
    @Min(1)
    @Max(5)
    @Column(name = "puntuacion")
    private Integer puntuacion;

    @Size(max = 500)
    @Column(name = "comentario")
    private String comentario;
}
