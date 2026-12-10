package com.agronet.agro_lb_common.repository.msMensajeria;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msMensajeria.MensajeriaNotificacion;

public interface MensajeriaNotificacionesRepository extends MongoRepository<MensajeriaNotificacion, String> {
    
}
