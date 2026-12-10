package com.agronet.agro_lb_common.entity.msAdministracion;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msAdministracion.TipoPolitica;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "politica")
public class Politica {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_politica")
    private Long idPolitica;

    @NotNull
    @Column(name = "tipo_politica", nullable = false)
    private TipoPolitica tipoPolitica;

    @NotBlank
    @Size(max = 255)
    @Column(name = "titulo", nullable = false)
    private String titulo;

    @NotBlank
    @Column(name = "contenido", nullable = false)
    private String contenido;

    @NotNull
    @Min(1)
    @Column(name = "version", nullable = false)
    private Integer version;

    @NotNull
    @Column(name = "vigente", nullable = false)
    private Boolean vigente = true;

    @NotNull
    @Column(name = "id_usuario_admin", nullable = false)       // referencia lógica
    private Long idUsuarioAdmin;

    @CreationTimestamp
    @Column(name = "fecha_publicacion", updatable = false)
    private LocalDateTime fechaPublicacion;
}
