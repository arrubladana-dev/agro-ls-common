package com.agronet.agro_lb_common.entity.usuarios;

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
@Table(name = "direcciones")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fk_id_usuario", nullable = false)
    private Long fkIdUsuario;

    @NotBlank
    @Column(name = "ciudad")
    private String ciudad;

    @Column(name = "detalles")
    private String detalles;

    @Column(name = "apartamento")
    private String apartamento;
}
