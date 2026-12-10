package com.agronet.agro_lb_common.repository.msUsuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agronet.agro_lb_common.entity.usuarios.Direccion;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    
}
