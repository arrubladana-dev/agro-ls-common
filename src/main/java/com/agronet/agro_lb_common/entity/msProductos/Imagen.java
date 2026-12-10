package com.agronet.agro_lb_common.entity.msProductos;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.Data;

@Data
@Document(collection = "imagen")
public class Imagen {
    
    @Id 
    private Integer id;

    private Integer fkIdProducto;

    private String url;
}
