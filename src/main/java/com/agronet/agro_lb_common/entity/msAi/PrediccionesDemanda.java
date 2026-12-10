package com.agronet.agro_lb_common.entity.msAi;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection = "predicciones_demanda")
public class PrediccionesDemanda {
    
    @Id
    private String id;

    @Field("id_producto")
    private String idProducto;

    @Field("periodo")
    private String periodo;                 

    @Field("cantidad_estimada")
    private Double cantidadEstimada;

    @Field("unidad_medida")
    private String unidadMedida;

    @Field("nivel_confianza")
    private Double nivelConfianza;

    @Field("fecha_generacion")
    private LocalDateTime fechaGeneracion;
}
