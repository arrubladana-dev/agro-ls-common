package com.agronet.agro_lb_common.repository.msAi;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.agronet.agro_lb_common.entity.msAi.AlertaFraude;

public interface AlertaFraudeRepository extends MongoRepository<AlertaFraude, String> {
    
}
