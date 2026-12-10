package com.agronet.agro_lb_common.entity.msMensajeria;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Document(collection = "mensajeria_notificaciones")
public class MensajeriaNotificacion {

    @Id
    private String id;

    @NotBlank
    private String idEmisor;

    @NotBlank
    private String idReceptor;

    @NotBlank
    private String contenido;

    @NotNull
    private LocalDateTime fechaEnvio;

    @NotNull
    private Boolean leido;
}
