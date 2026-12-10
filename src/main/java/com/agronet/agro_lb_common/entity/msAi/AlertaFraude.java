package com.agronet.agro_lb_common.entity.msAi;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.agronet.agro_lb_common.enums.msIA.EstadoAlertaFraude;
import com.agronet.agro_lb_common.enums.msIA.TipoAlertaFraude;

import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

@Data
@Document(collection = "alertas_fraude")
public class AlertaFraude {
    
    @Id
    private String id;

    @NotNull
    @Field("tipo_alerta")
    private TipoAlertaFraude tipoAlerta;

    @NotNull
    @Field("id_usuario")                    
    private Long idUsuario;

    @Field("id_pedido")                    
    private Long idPedido;

    @Field("id_pago")                       
    private Long idPago;

    @NotBlank
    @Field("motivo")
    private String motivo;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    @Field("puntaje_riesgo")
    private Double puntajeRiesgo;

    @NotNull
    @Field("estado")
    private EstadoAlertaFraude estado = EstadoAlertaFraude.PENDIENTE;

    @Field("id_usuario_admin_revisor")      
    private Long idUsuarioAdminRevisor;

    @NotNull
    @PastOrPresent
    @Field("fecha_deteccion")
    private LocalDateTime fechaDeteccion;

    @Field("fecha_revision")
    private LocalDateTime fechaRevision;
}
