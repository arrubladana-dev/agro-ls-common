package com.agronet.agro_lb_common.repository.msProductos;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msProductos.Producto;

public interface ProductoRepository extends MongoRepository<Producto, Integer> {
    
}
