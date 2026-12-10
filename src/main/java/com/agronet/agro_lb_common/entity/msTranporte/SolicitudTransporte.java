package com.agronet.agro_lb_common.entity.msTranporte;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.agronet.agro_lb_common.enums.msTransporte.EstadoEnvio;
import com.agronet.agro_lb_common.enums.msTransporte.RolSolicitante;
import com.agronet.agro_lb_common.enums.msTransporte.TipoEntrega;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Entity
@Table(name = "solicitud_Transporte")
public class SolicitudTransporte {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idSolicitud;

    @NotNull
    @Column(name = "id_pedido")              // referencia lógica -> Pedidos
    private Long idPedido;

    @NotNull
    @Column(name = "id_usuario_solicitante") // referencia lógica -> Usuarios
    private Long idUsuarioSolicitante;

    @NotNull
    @Column(name = "rol_solicitante")
    private RolSolicitante rolSolicitante;

    @Column(name = "id_usuario_transportador")                 // referencia lógica, null al inicio
    private Long idUsuarioTransportador;

    @NotBlank
    @Column(name = "direccion_origen")
    private String direccionOrigen;

    @NotBlank
    @Column(name = "direccion_destino")
    private String direccionDestino;

    @Column(name = "place_id_origen")
    private String placeIdOrigen;

    @Column(name = "place_id_destino")
    private String placeIdDestino;

    @Column(name = "latitud_origen")
    private BigDecimal latitudOrigen;

    @Column(name = "longitud_origen")
    private BigDecimal longitudOrigen;

    @Column(name = "latitud_destino")
    private BigDecimal latitudDestino;

@Column(name = "longitud_destino")
private BigDecimal longitudDestino;

    @NotNull
    @Column(name = "tipo_entrega")
    private TipoEntrega tipoEntrega;

    @NotNull
    @Positive
    @Column(name = "cantidad_productos")
    private BigDecimal cantidadProductos;

    @PositiveOrZero
    @Column(name = "peso_total_kg")
    private BigDecimal pesoTotalKg;

    @PositiveOrZero
    @Column(name = "distancia_estimada_km")
    private BigDecimal distanciaEstimadaKm;

    @PositiveOrZero
    @Column(name = "tiempo_estimado_min")
    private Integer tiempoEstimadoMin;

    @PositiveOrZero
    @Column(name = "costo_envio_calculado")
    private BigDecimal costoEnvioCalculado;

    @Column(name = "id_config")                                // FK interna -> Tarifa_Configuracion
    private Long idConfig;

    @NotNull
    @Column(name = "estado_envio")
    private EstadoEnvio estadoEnvio;

    @CreationTimestamp
    @Column(name = "fecha_solicitud")
    private LocalDateTime fechaSolicitud;

    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega;
    
}
