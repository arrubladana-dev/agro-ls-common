package com.agronet.agro_lb_common.repository.msPedidos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agronet.agro_lb_common.entity.msPedidosPagos.Calificacion;

public interface calificacionRepository extends JpaRepository<Calificacion, Long> {
    
}
