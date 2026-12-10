package com.agronet.agro_lb_common.entity.msAi;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.agronet.agro_lb_common.enums.msIA.EmisorChatbot;
import com.agronet.agro_lb_common.enums.msIA.EstadoChatbot;

import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

@Data
@Document(collection = "conversaciones_chatbot")
public class ConversacionesChatbot {
    
    @Id
    private String id;

    @NotNull
    @Field("id_usuario")
    private Long idUsuario;

    @NotNull
    @Field("estado")
    private EstadoChatbot estado = EstadoChatbot.ACTIVA;

    @Valid
    @NotEmpty
    @Field("mensajes")
    private List<MensajeChatbot> mensajes;

    @NotNull
    @PastOrPresent
    @Field("fecha_inicio")
    private LocalDateTime fechaInicio;

    @Data
    public static class MensajeChatbot {
        @NotNull
        @Field("emisor")
        private EmisorChatbot emisor;
        @NotBlank
        @Field("contenido")
        private String contenido;
        @NotNull
        @PastOrPresent
        @Field("fecha")
        private LocalDateTime fecha;
    }
}
