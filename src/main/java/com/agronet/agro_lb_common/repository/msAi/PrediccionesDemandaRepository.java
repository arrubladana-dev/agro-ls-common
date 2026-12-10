package com.agronet.agro_lb_common.repository.msAi;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msAi.PrediccionesDemanda;

public interface PrediccionesDemandaRepository extends MongoRepository<PrediccionesDemanda, String> {
    
}
