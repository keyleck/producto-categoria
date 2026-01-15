package com.caleb.producto_categoria.repositories;

import com.caleb.producto_categoria.entities.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol,Long> {
    Optional<Rol> findByNameRol(String rolUser);
//    Rol findByNameRol(String name);
}
