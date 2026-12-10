package com.agronet.agro_lb_common.repository.msProductos;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msProductos.Imagen;

public interface ImagenRepository extends MongoRepository<Imagen, Integer> {
    
}
