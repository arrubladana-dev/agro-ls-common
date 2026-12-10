package com.agronet.agro_lb_common.entity.msAdministracion;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.agronet.agro_lb_common.enums.msAdministracion.TipoReporte;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "reporte")
public class Reporte {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Long id;

    @Column(name = "tipo_reporte")
    private TipoReporte tipoReporte;

    @Column(name = "id_usuario_admin")       
    private Long idUsuarioAdmin;

    @CreationTimestamp
    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;
}
