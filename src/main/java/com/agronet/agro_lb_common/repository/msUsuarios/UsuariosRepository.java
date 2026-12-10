package com.agronet.agro_lb_common.repository.msUsuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agronet.agro_lb_common.entity.usuarios.Usuarios;

public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {
    
}
