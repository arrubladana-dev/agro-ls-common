package com.agronet.agro_lb_common.repository.msAi;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msAi.Recomendaciones;

public interface RecomendacionesRepository extends MongoRepository<Recomendaciones, String> {
    
}
