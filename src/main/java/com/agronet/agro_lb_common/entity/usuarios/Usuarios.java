package com.agronet.agro_lb_common.entity.usuarios;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "nombre")
    private String nombre;

    @NotBlank
    @Email
    @Size(max = 255)
    @Column(name = "correo")
    private String correo;

    @NotBlank
    @Size(min = 8, max = 255)
    @Column(name = "contrasena")
    private String contrasena;

    @Size(max = 20)
    @Column(name = "telefono")
    private String telefono;

    @NotBlank
    @Column(name = "rol")
    private String rol;

    @NotBlank
    @Column(name = "estado")
    private String estado;

    @NotNull
    @PastOrPresent
    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;
}
