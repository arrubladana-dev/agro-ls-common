package com.agronet.agro_lb_common.entity.msTranporte;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msTransporte.RolConfirma;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "confirmacion_Entrega")
public class ConfirmacionEntrega {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idConfirmacion;

    @NotNull
    @Column(name = "id_solicitud")          
    private Long idSolicitud;

    @NotNull
    @Column(name = "rol_confirma")
    private RolConfirma rolConfirma;

    @Size(max = 255)
    @Column(name = "observacion")
    private String observacion;

    @CreationTimestamp
    @Column(name = "fecha_confirmacion")
    private LocalDateTime fechaConfirmacion;
}
