package com.agronet.agro_lb_common.entity.msProductos;

import java.math.BigDecimal;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Document(collection = "productos")
public class Producto {

    @Id
    private Integer id;

    @NotNull
    private Integer idUsuarioPropietario;

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    @NotNull
    @PositiveOrZero
    private BigDecimal precio;

    @NotNull
    @PositiveOrZero
    private Integer cantidadDisponible;

    @Size(max = 50)
    private String unidadMedida;

    @Size(max = 100)
    private String origen;

    @Size(max = 50)
    private String estadoModeracion;
}
