package com.agronet.agro_lb_common.entity.msAi;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection = "recomendaciones")
public class Recomendaciones {
    
    @Id
    private String id;

    @Field("id_usuario")
    private Long idUsuario;

    @Field("productos_recomendados")
    private List<ProductoRecomendado> productosRecomendados;

    @Field("fecha_generacion")
    private LocalDateTime fechaGeneracion;

    @Data
    public static class ProductoRecomendado {
        @Field("id_producto")
        private String idProducto;
        @Field("puntaje")
        private Double puntaje;
    }
}
